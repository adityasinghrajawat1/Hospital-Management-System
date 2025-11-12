package com.ms.exception;


import com.ms.constant.Message;

public class RequestFailedException extends RuntimeException
{
    public RequestFailedException()
    {
        super(Message.REQUEST+Message.TAB+Message.FAILED+Message.DOT);
    }

    public RequestFailedException(String msg)
    {
        super(msg);
    }
}
