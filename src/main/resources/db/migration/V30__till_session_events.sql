-- One NFC card per venue: a tap opens the customer's window on the till and
-- the cashier does everything from there. Each action is logged per visit
-- (who did it), and the customer's phone shows the same list live.
CREATE TABLE spend_session_events (
    id          UUID         PRIMARY KEY DEFAULT gen_random_uuid(),
    session_id  UUID         NOT NULL REFERENCES spend_sessions(id) ON DELETE CASCADE,
    kind        VARCHAR(16)  NOT NULL,   -- STAMP | COINS | USE | BUY
    title       VARCHAR(200),
    amount      INTEGER      NOT NULL DEFAULT 0,
    staff_id    UUID         REFERENCES users(id) ON DELETE SET NULL,
    created_at  TIMESTAMPTZ  NOT NULL DEFAULT now(),
    updated_at  TIMESTAMPTZ  NOT NULL DEFAULT now(),
    version     BIGINT       NOT NULL DEFAULT 0
);
CREATE INDEX idx_spend_events_session ON spend_session_events (session_id, created_at);
