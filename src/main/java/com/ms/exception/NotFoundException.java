package com.ms.exception;

import com.ms.constant.Message;

public class NotFoundException extends RuntimeException
{
    public NotFoundException()
    {
        super(Message.NOT+Message.TAB+Message.FOUND+Message.DOT);
    }

    public NotFoundException(String msg)
    {
        super(msg);
    }

    public static NotFoundException getExceptionWithDesc(String entity)
    {
        return new  NotFoundException(entity+Message.TAB+Message.NOT+Message.TAB+Message.FOUND+Message.DOT);
    }
}
