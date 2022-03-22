-- CREATE DATABASE IF NOT EXISTS eazydata;
-- CREATE DATABASE IF NOT EXISTS eazyscience;


IF NOT EXISTS (SELECT * FROM sys.databases WHERE name = 'eazydata')
BEGIN
  CREATE DATABASE eazydata;
END;
GO
--
--
-- IF NOT EXISTS (SELECT * FROM sys.databases WHERE name = 'eazyscience')
-- BEGIN
--   CREATE DATABASE eazyscience;
-- END;
-- GO


CREATE DATABASE eazydata;
GO
USE eazydata;
