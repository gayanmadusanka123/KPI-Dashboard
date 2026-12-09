# KPI-Dashboard
3rd year Industry project (UCSC)

Country	    Indicator	                        FRED series ID	    Frequency
Sri Lanka   Inflation (CPI percentage change)	FPCPITOTLZGLKA	    Annual
US	        Consumer Price Index	            CPIAUCSL	        Monthly
US	        Federal Funds Effective Rate	    FEDFUNDS	        Monthly

Sri Lanka (LKA)
- World Bank GDP growth
- World Bank inflation
- World Bank unemployment
- FRED Sri Lanka inflation

United States (USA)
- FRED CPI
- FRED Federal Funds Rate

Sri Lankan inflation
GET http://localhost:8082/api/external-data/indicators?provider=FRED&indicatorCode=FPCPITOTLZGLKA&countryCode=LKA&startDate=2020-01-01&endDate=2025-12-31

US interest rate
GET http://localhost:8082/api/external-data/indicators?provider=FRED&indicatorCode=FEDFUNDS&countryCode=USA&startDate=2020-01-01&endDate=2025-12-31

US Federal Funds Effective Rate
GET http://localhost:8082/api/external-data/indicators?provider=FRED&indicatorCode=FEDFUNDS&countryCode=USA&startDate=2020-01-01&endDate=2025-12-31

To run the python services
celery -A celery_app:celery_app worker --loglevel=INFO --pool=solo

uv run celery -A celery_app:celery_app worker --loglevel=INFO --pool=solo

python -c "from tasks import test_kpi_forecasting; result = test_kpi_forecasting.delay(); print('Task ID:', result.id); print('Result:', result.get(timeout=180))"

uv run uvicorn api:app --reload --port 8000

to run celery beat
uv run celery -A celery_app:celery_app beat --loglevel=INFO

Test without waiting until 2 AM
uv run celery -A celery_app:celery_app call tasks.nightly_retraining_task
