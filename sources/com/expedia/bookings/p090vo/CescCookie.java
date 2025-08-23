package com.expedia.bookings.p090vo;

import java.util.List;
import kotlin.Metadata;

/* compiled from: CescCookie.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\r\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nR\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/vo/CescCookie;", "", "<init>", "()V", "cid", "", "getCidValue", "", "getCidTime", "", "()Ljava/lang/Long;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CescCookie {
    public static final int $stable = 8;
    private final List<Object> cid;

    public final Long getCidTime() {
        List<Object> list = this.cid;
        if (list != null && list.size() >= 2) {
            Object obj = this.cid.get(1);
            Double d14 = obj instanceof Double ? (Double) obj : null;
            if (d14 != null) {
                return Long.valueOf((long) d14.doubleValue());
            }
        }
        return null;
    }

    public final String getCidValue() {
        List<Object> list = this.cid;
        if (list != null && !list.isEmpty()) {
            Object obj = this.cid.get(0);
            if (obj instanceof String) {
                return (String) obj;
            }
        }
        return null;
    }
}
