import os
from celery import Celery
from celery.schedules import crontab

celery_app = Celery(
    "kpi_ml",
    broker=os.getenv(
        "CELERY_BROKER_URL",
        "redis://localhost:16379/0"
    ),
    backend=os.getenv(
        "CELERY_RESULT_BACKEND",
        "redis://localhost:16379/1"
    ),
    include=["tasks"]
)

celery_app.conf.timezone = "Asia/Colombo"
celery_app.conf.enable_utc = True

celery_app.conf.beat_schedule = {
    "nightly-kpi-forecast-retraining": {
        "task": "tasks.nightly_retraining_task",
        "schedule": crontab(
            hour=2,
            minute=0
        ),
    },
}

"""
celery -A celery_app:celery_app worker --loglevel=INFO --pool=solo

uv run celery -A celery_app:celery_app worker --loglevel=INFO --pool=solo

python -c "from tasks import test_kpi_forecasting; result = test_kpi_forecasting.delay(); print('Task ID:', result.id); print('Result:', result.get(timeout=180))"

uv run uvicorn api:app --reload --port 8000

to run celery beat
uv run celery -A celery_app:celery_app beat --loglevel=INFO

Test without waiting until 2 AM
uv run celery -A celery_app:celery_app call tasks.nightly_retraining_task

"""