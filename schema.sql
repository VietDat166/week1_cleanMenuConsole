use clean_food_db;
 
 CREATE TABLE categories (ctgID VARCHAR(10), name VARCHAR(50), description TEXT );
 ALTER TABLE categories ADD PRIMARY KEY (ctgID);
 
 CREATE TABLE products (prdID VARCHAR(10), ctgID VARCHAR(10), name VARCHAR(50), price DECIMAL(10,0),
 stock int, 
 PRIMARY KEY (prdID), 
 FOREIGN KEY (ctgID) REFERENCES categories(ctgID)
 ON DELETE CASCADE ON UPDATE CASCADE
 );