package com.onetrust.otpublishers.headless.p157UI.UIProperty;

import androidx.annotation.NonNull;

/* renamed from: com.onetrust.otpublishers.headless.UI.UIProperty.p */
/* loaded from: classes11.dex */
public class C19658p {

    /* renamed from: a */
    public String f65330a;

    /* renamed from: b */
    public String f65331b;

    /* renamed from: c */
    public String f65332c;

    /* renamed from: a */
    public String m55664a() {
        String str = this.f65331b;
        if (str == null) {
            return str;
        }
        if ("".equalsIgnoreCase(str.trim())) {
            return null;
        }
        return this.f65331b;
    }

    /* renamed from: b */
    public boolean m55665b() {
        return !String.valueOf(false).equalsIgnoreCase(this.f65330a);
    }

    @NonNull
    public String toString() {
        return "LogoProperty{show='" + this.f65330a + "', url='" + this.f65331b + "', height='" + ((String) null) + "', width='" + ((String) null) + "', contentDescription='" + this.f65332c + "'}";
    }
}
