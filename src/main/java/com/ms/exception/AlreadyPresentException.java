package com.ms.exception;

import com.ms.constant.Message;

public class AlreadyPresentException extends RuntimeException
{
    public AlreadyPresentException()
    {
        super(Message.ALREADY+Message.TAB+Message.PRESENT+Message.DOT);
    }

    public AlreadyPresentException(String msg)
    {
            super(msg);
    }

    public static AlreadyPresentException getExceptionWithDesc(String entity)
    {
        return new AlreadyPresentException(entity+Message.TAB+Message.ALREADY+Message.TAB+Message.PRESENT+Message.DOT);
    }
}
