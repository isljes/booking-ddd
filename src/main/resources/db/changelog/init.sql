CREATE TABLE bookings (
                          id UUID PRIMARY KEY,
                          user_id VARCHAR(255) NOT NULL,
                          start_time_slot TIMESTAMP NOT NULL,
                          end_time_slot TIMESTAMP NOT NULL,
                          final_price_value DECIMAL(19,2),
                          currency VARCHAR(10),
                          status VARCHAR(50) NOT NULL,
                          version BIGINT
);

CREATE TABLE booking_items (
                               id UUID PRIMARY KEY,
                               booking_id UUID NOT NULL REFERENCES bookings(id) ON DELETE CASCADE,
                               resource_id VARCHAR(255) NOT NULL,
                               name VARCHAR(255) NOT NULL,
                               type VARCHAR(100) NOT NULL,
                               price DECIMAL(19,2) NOT NULL,
                               currency VARCHAR(10) NOT NULL
);
