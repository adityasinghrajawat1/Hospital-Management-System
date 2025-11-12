package com.ms.exception;

import com.ms.constant.Message;

public class InvalidTypeException extends RuntimeException
{
        public InvalidTypeException(String msg)
        {
            super(msg);
        }

        public static InvalidTypeException getException()
        {
            return new InvalidTypeException(Message.INVALID+Message.TAB+Message.DEPARTMENT+Message.DOT);
        }
}
