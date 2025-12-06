# Angular 16 cần Node 16–18 để tránh lỗi @types/node
FROM node:18-alpine

WORKDIR /app

COPY package*.json ./
RUN npm install

COPY . .

# Angular dev server listen trên mạng LAN container
EXPOSE 4200

CMD ["npm", "start", "--", "--host", "0.0.0.0", "--port", "4200"]
