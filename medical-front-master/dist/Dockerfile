FROM nginx:1.29.0
ENV NGINX_ENVSUBST_OUTPUT_DIR=/etc/nginx/conf.d
ENV NGINX_ENVSUBST_TEMPLATE_DIR=/etc/nginx/templates
VOLUME ["$NGINX_ENVSUBST_OUTPUT_DIR"]
ADD default.conf.template $NGINX_ENVSUBST_TEMPLATE_DIR/
ADD nginx.conf /etc/nginx/nginx.conf
ADD html /usr/share/nginx/html
