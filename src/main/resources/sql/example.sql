DROP TABLE IF EXISTS locrecords;
DROP TABLE IF EXISTS flight;


CREATE TABLE flight (
                        id BIGSERIAL PRIMARY KEY,

                        departure_time TIMESTAMP,

                        departure_airport VARCHAR(255),
                        arrival_airport VARCHAR(255),

                        departure_longitude DOUBLE PRECISION,
                        departure_latitude DOUBLE PRECISION,

                        arrival_longitude DOUBLE PRECISION,
                        arrival_latitude DOUBLE PRECISION
);

CREATE TABLE locrecords (
                            id BIGSERIAL PRIMARY KEY,

                            flight_id BIGINT,
                            loc_longitude DOUBLE PRECISION,
                            loc_latitude DOUBLE PRECISION,

                            time TIMESTAMP,

                            CONSTRAINT fk_flight
                                FOREIGN KEY (flight_id)
                                    REFERENCES flight (id)
                                    ON DELETE CASCADE
                                    ON UPDATE CASCADE
);


INSERT INTO flight (
    departure_time, departure_airport, arrival_airport,
    departure_longitude, departure_latitude,
    arrival_longitude, arrival_latitude
)
VALUES
('2025-01-10 08:30:00', 'IST', 'AMS', 28.975834, 41.009633, 4.763385, 52.310539),
('2025-01-10 09:15:00', 'SAW', 'ESB', 29.309200, 40.978100, 32.990875, 39.927238),
('2025-01-10 11:00:00', 'ADB', 'AYT', 27.157200, 38.292400, 30.800461, 36.897949),
('2025-01-10 14:45:00', 'IST', 'LAX', 28.978599, 41.008469, -118.408530, 33.941589),
('2025-01-10 17:20:00', 'ESB', 'IST', 32.993145, 39.949013, 28.976018, 41.012241);




INSERT INTO locrecords (flight_id, loc_longitude, loc_latitude, time) VALUES
(1, 28.978450, 41.010210, '2025-12-05 20:30:00'),
(1, 29.120123, 41.150876, '2025-12-05 20:32:00'),
(1, 29.560981, 41.510234, '2025-12-05 20:34:00'),
(1, 30.902344, 42.020111, '2025-12-05 20:36:00'),
(1, 3.982100,  52.001202, '2025-12-05 20:39:00'),
(1, 4.752800,  52.310001, '2025-12-05 20:42:00');


INSERT INTO locrecords (flight_id, loc_longitude, loc_latitude, time) VALUES
(2, 29.320501, 40.990201, '2025-12-05 20:42:00'),
(2, 29.600200, 41.200502, '2025-12-05 20:44:00'),
(2, 30.100305, 41.600992, '2025-12-05 20:46:00'),
(2, 31.220929, 40.930405, '2025-12-05 20:48:00'),
(2, 32.450120, 40.300501, '2025-12-05 20:51:00'),
(2, 32.990600, 39.927500, '2025-12-05 20:54:00');


INSERT INTO locrecords (flight_id, loc_longitude, loc_latitude, time) VALUES
(3, 27.200122, 38.310002, '2025-12-05 21:24:00'),
(3, 27.900100, 38.600100, '2025-12-05 21:26:00'),
(3, 28.700302, 38.990202, '2025-12-05 21:28:00'),
(3, 29.500351, 37.850009, '2025-12-05 21:30:00'),
(3, 30.300550, 36.990123, '2025-12-05 21:33:00'),
(3, 30.800350, 36.898700, '2025-12-05 21:36:00');


INSERT INTO locrecords (flight_id, loc_longitude, loc_latitude, time) VALUES
(4, 28.990200, 41.020100, '2025-12-05 21:36:00'),
(4, 30.100801, 41.800123, '2025-12-05 21:38:00'),
(4, 31.800400, 42.500900, '2025-12-05 21:40:00'),
(4, 10.401250, 50.300112, '2025-12-05 21:42:00'),
(4, -20.100200, 45.200800, '2025-12-05 21:45:00'),
(4, -118.40800, 33.941000, '2025-12-05 21:48:00');


INSERT INTO locrecords (flight_id, loc_longitude, loc_latitude, time) VALUES
(5, 33.100202, 39.990200, '2025-12-05 21:48:00'),
(5, 32.600801, 40.200450, '2025-12-05 21:50:00'),
(5, 31.900301, 40.700781, '2025-12-05 21:52:00'),
(5, 30.700301, 41.001552, '2025-12-05 21:54:00'),
(5, 29.900441, 41.200500, '2025-12-05 21:57:00'),
(5, 28.976200, 41.012300, '2025-12-05 22:00:00');


