services:
  mysql:
    image: mysql:8.4
    container_name: database-banking
    restart: unless-stopped
    environment:
      MYSQL_ROOT_PASSWORD: root
      MYSQL_DATABASE: banking
      MYSQL_USER: saran
      MYSQL_PASSWORD: sothea111
    ports:
      - "3308:3306"
    volumes:
      - mysql_data:/var/lib/mysql

volumes:
  mysql_data: