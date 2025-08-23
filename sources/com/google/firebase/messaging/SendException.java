package com.google.firebase.messaging;

import java.util.Locale;

/* loaded from: classes10.dex */
public final class SendException extends Exception {

    /* renamed from: d */
    public final int f63896d;

    public SendException(String str) {
        super(str);
        this.f63896d = m53395a(str);
    }

    /* renamed from: a */
    public final int m53395a(String str) {
        if (str == null) {
            return 0;
        }
        String lowerCase = str.toLowerCase(Locale.US);
        lowerCase.getClass();
        switch (lowerCase) {
        }
        return 0;
    }
}
