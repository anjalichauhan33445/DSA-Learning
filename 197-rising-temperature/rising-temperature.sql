# Write your MySQL query statement below
with prev_dates as (
    select id, temperature, recordDate, 
    lag(temperature) over(order by recordDate) as prev_temp,
    lag(recordDate) over(order by recordDate) as prev_date
    from weather
)

select id as Id from prev_dates
where prev_date  = DATE_SUB(recordDate,INTERVAL 1 DAY)
and temperature>prev_temp;