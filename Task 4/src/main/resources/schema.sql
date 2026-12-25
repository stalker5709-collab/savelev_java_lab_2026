CREATE TABLE IF NOT EXISTS course (
                                      id INTEGER PRIMARY KEY AUTO_INCREMENT,
                                      title VARCHAR(255) NOT NULL,
    description VARCHAR(1000)
    );

INSERT INTO course (title, description) VALUES
                                            ('Java для начинающих', 'Изучаем основы Java с нуля'),
                                            ('Spring Framework', 'Разработка приложений на Spring'),
                                            ('Базы данных и SQL', 'Реляционные базы данных и язык SQL');