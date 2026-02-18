#!/bin/bash

ROOT_DIR=$(pwd)/src/main/java/com/gcp/iot/web

echo "생성 될 경로예요. : $ROOT_DIR"

while true :
do
  read -p "하위 경로가 있으신가요? (y/n) : " HAS_OTHER_PATH

  if [ "$HAS_OTHER_PATH" == "y" ] || [ "$HAS_OTHER_PATH" == "Y" ]; then
      read -p "하위 경로를 입력해 주세요. e.g) /example : " OTHER_PATH
      FULL_PATH="$ROOT_DIR$OTHER_PATH"
      break
    elif [ "$HAS_OTHER_PATH" == "n" ] || [ "$HAS_OTHER_PATH" == "N" ]; then
      FULL_PATH="$ROOT_DIR"
      break
    else
      echo "올바르지 않은 명령어예요. 다시 입력해 주세요."
  fi
done

read -p "생성할 도메인 이름을 입력해 주세요. : " DOMAIN

DOMAIN_DIR="$FULL_PATH/$DOMAIN"

SUB_DIRS=("service/impl" "mapper" "vo" "web")

if [ ! -d "$DOMAIN_DIR" ]; then
  mkdir -p "$DOMAIN_DIR"
  echo "폴더가 생성되었어요. 경로: $DOMAIN_DIR"
fi

for sub in "${SUB_DIRS[@]}"; do
  dir="$DOMAIN_DIR/$sub"
  if [ ! -d "$dir" ]; then
    mkdir -p "$dir"
    echo "하위 폴더가 생성되었어요. 경로: $dir"
  fi
done
