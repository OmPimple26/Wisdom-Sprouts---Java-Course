USE world;

SELECT Name, Continent FROM country;

SELECT Name FROM city WHERE CountryCode = 'JPN';

SELECT Name, Population FROM country WHERE Population > 100000000;

SELECT Name, Population FROM city WHERE Population BETWEEN 1000000 AND 5000000;

SELECT Name, Population FROM country ORDER BY Population DESC LIMIT 10;

SELECT Name, Population FROM city WHERE CountryCode='CHN' ORDER BY Population DESC;

SELECT SUM(Population) AS TotalPopulation FROM country WHERE Continent='Asia';

SELECT AVG(Population) AS AveragePopulation FROM city WHERE CoountryCode='Asia';

SELECT Continent, COUNT(*) AS NumberOfCountries FROM Country GROUP BY Continent;

SELECT Continent, Avg(LifeExpectancy) AS AverageLifeExpectancy FROM Country GROUP BY Continent;

SELECT city.Name as CityName, country.Name as CountryName
FROM city
Join country ON city.CountryCode = country.Code;


-- 19 Queries ->
SELECT SUM(Population) AS TotalPopulation FROM Country;

SELECT Name, Population FROM country ORDER BY Population DESC LIMIT 10;

SELECT Name, Population FROM country ORDER BY Population ASC LIMIT 10;

SELECT COUNT(*) AS TotalCountries FROM country;

SELECT AVG(Population) AS AveragePopulation FROM country;

SELECT Continent, SUM(Population) AS TotalPopulation FROM country GROUP BY Continent;

SELECT Name, Population FROM country
WHERE Population>X ORDER BY Population DESC;

SELECT Name, Population FROM country
WHERE Population<X ORDER BY Population ASC;

SELECT Name, Population FROM country WHERE Name='CountryName';

SELECT cl.Language FROM countrylanguage cl
JOIN country c ON cl.CountryCode = c.Code
WHERE c.Name = 'CountryName';

SELECT COUNT(DISTINCT Language) AS TotalLanguages FROM countryLanguage;

SELECT Language, COUNT(*) AS CountryCount FROM countrylanguage GROUP BY
Language ORDER BY CountryCount DESC LIMIT 10;

SELECT Name, GNP/Population AS GDPPerCapita FROM Country ORDER BY GDPPerCapita DESC;

SELECT AVG(LifeExpectancy) AS AverageLifeExpectancy FROM country;

SELECT Name, LifeExpectancy FROM country ORDER BY LifeExpectancy DESC LIMIT 10;

SELECT Name, LifeExpectancy FROM country ORDER BY LifeExpectancy ASC LIMIT 10;

SELECT * FROM city WHERE Name='CityName';

SELECT Name, Population FROM city ORDER BY Population DESC LIMIT 10;

SELECT COUNT(*) AS TotalCities FROM city;