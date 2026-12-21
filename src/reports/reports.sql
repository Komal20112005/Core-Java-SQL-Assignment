USE loanapp;

-- REPORT 1: APPLICATION REGISTRATION

SELECT
    l.application_id,
    l.application_number,
    c.customer_id,
    c.name AS customer_name,
    l.product,
    l.requested_amount,
    l.tenure_months,
    l.monthly_income
FROM loan l
JOIN customer c
ON l.customer_id = c.customer_id
ORDER BY l.application_id;

-- REPORT 2: PRODUCT-WISE LOAN PIPELINE

SELECT
    product,
    status,
    COUNT(application_id) AS total_applications,
    SUM(requested_amount) AS total_requested_amount,
    AVG(requested_amount) AS average_loan_amount
FROM loan
GROUP BY product, status
ORDER BY product, status;

-- REPORT 3: DISBURSEMENT SUMMARY

SELECT
    l.product,
    COUNT(d.disbursement_id) AS total_disbursements,
    SUM(d.amount) AS total_disbursed_amount,
    AVG(d.amount) AS average_disbursed_amount
FROM loan l
JOIN disbursement d
ON l.application_id = d.application_id
GROUP BY l.product
ORDER BY total_disbursed_amount DESC;

-- REPORT 4: OVERDUE REVIEWS

SELECT
    l.application_id,
    c.name AS customer_name,
    l.product,
    l.requested_amount,
    l.status,
    l.submitted_at,
    DATEDIFF(CURRENT_DATE, DATE(l.submitted_at))
        AS pending_days
FROM loan l
JOIN customer c
ON l.customer_id = c.customer_id
WHERE l.status = 'UNDER_REVIEW'
AND DATEDIFF(CURRENT_DATE, DATE(l.submitted_at)) > 2
ORDER BY pending_days DESC;

-- REPORT 5: APPLICATIONS WITHOUT DISBURSEMENT

SELECT
    l.application_id,
    c.customer_id,
    c.name AS customer_name,
    l.product,
    l.requested_amount,
    l.status
FROM loan l
JOIN customer c
ON l.customer_id = c.customer_id
LEFT JOIN disbursement d
ON l.application_id = d.application_id
WHERE d.application_id IS NULL
ORDER BY l.application_id;

-- REPORT 6: REPEAT APPLICANTS

SELECT
    c.customer_id,
    c.name AS customer_name,
    c.mobile,
    COUNT(l.application_id) AS total_applications,
    SUM(l.requested_amount) AS total_requested_amount
FROM customer c
JOIN loan l
ON c.customer_id = l.customer_id
GROUP BY c.customer_id, c.name, c.mobile
HAVING COUNT(l.application_id) > 1
ORDER BY total_applications DESC;









