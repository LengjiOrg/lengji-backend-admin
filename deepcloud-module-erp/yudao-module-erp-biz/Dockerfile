## AdoptOpenJDK 停止发布 OpenJDK 二进制，而 Eclipse Temurin 是它的延伸，提供更好的稳定性
## 感谢复旦核博士的建议！灰子哥，牛皮！
FROM data.wuhanlengji.com/eclipse-temurin:21-jre

# 安装Python环境
RUN apt-get update && \
    apt-get install -y --no-install-recommends python3 python3-pip python3-venv && \
    ln -s /usr/bin/python3 /usr/bin/python && \
    # 清理缓存减少镜像体积
    apt-get clean && \
    rm -rf /var/lib/apt/lists/*

## 创建目录，并使用它作为工作目录
RUN mkdir -p /yudao-module-erp-biz
WORKDIR /yudao-module-erp-biz

## 创建虚拟环境并安装 Python 依赖
RUN python3 -m venv /venv
ENV PATH="/venv/bin:$PATH"

## 将 requirements.txt 复制到工作目录
COPY requirements.txt /yudao-module-erp-biz

## 安装 Python 依赖
RUN pip install --no-cache-dir -r requirements.txt -i https://pypi.tuna.tsinghua.edu.cn/simple --trusted-host pypi.tuna.tsinghua.edu.cn

## 复制所有 Python 脚本到镜像中的 scripts 目录
COPY src/main/resources/scripts /yudao-module-erp-biz/scripts

## 将后端项目的 Jar 文件，复制到镜像中
COPY ./target/yudao-module-erp-biz.jar app.jar

## 设置 TZ 时区
## 设置 JAVA_OPTS 环境变量，可通过 docker run -e "JAVA_OPTS=" 进行覆盖
ENV TZ=Asia/Shanghai JAVA_OPTS="-Xms512m -Xmx512m" PYTHON_SCRIPTS_DIR="/yudao-module-erp-biz/scripts"

ARG MY_ENV_VAR
ENV PROFILE=${MY_ENV_VAR:-default}

## 暴露后端项目的 48088 端口
EXPOSE 48088

## 启动后端项目
CMD java ${JAVA_OPTS} -Djava.security.egd=file:/dev/./urandom -Dspring.profiles.active=$PROFILE -jar app.jar
