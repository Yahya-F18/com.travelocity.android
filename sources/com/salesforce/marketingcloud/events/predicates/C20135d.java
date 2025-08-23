package com.salesforce.marketingcloud.events.predicates;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.events.C20129g;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.events.predicates.d */
/* loaded from: classes11.dex */
public class C20135d extends AbstractC20139h<Integer> {

    /* renamed from: com.salesforce.marketingcloud.events.predicates.d$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f68650a;

        static {
            int[] iArr = new int[C20129g.a.values().length];
            f68650a = iArr;
            try {
                iArr[C20129g.a.f68625a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f68650a[C20129g.a.f68626b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f68650a[C20129g.a.f68627c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f68650a[C20129g.a.f68628d.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f68650a[C20129g.a.f68629e.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f68650a[C20129g.a.f68630f.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public C20135d(Object obj, @NonNull C20129g.a aVar, Object obj2) {
        super(obj, aVar, obj2);
    }

    @Override // com.salesforce.marketingcloud.events.predicates.AbstractC20139h
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer mo57909a(Object obj) {
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        if (obj instanceof Number) {
            return Integer.valueOf(((Number) obj).intValue());
        }
        if (!(obj instanceof String)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt((String) obj));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004f A[RETURN] */
    @Override // com.salesforce.marketingcloud.events.predicates.AbstractC20139h
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean mo57910a(java.lang.Integer r3, @androidx.annotation.NonNull com.salesforce.marketingcloud.events.C20129g.a r4, java.lang.Integer r5) throws java.lang.UnsupportedOperationException {
        /*
            r2 = this;
            r2 = 0
            if (r3 == 0) goto L5a
            if (r5 == 0) goto L5a
            int[] r0 = com.salesforce.marketingcloud.events.predicates.C20135d.a.f68650a
            int r1 = r4.ordinal()
            r0 = r0[r1]
            r1 = 1
            switch(r0) {
                case 1: goto L56;
                case 2: goto L50;
                case 3: goto L44;
                case 4: goto L39;
                case 5: goto L2e;
                case 6: goto L23;
                default: goto L11;
            }
        L11:
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.util.Locale r3 = java.util.Locale.ENGLISH
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r5 = "Operator %s not supported for Integer data types."
            java.lang.String r3 = java.lang.String.format(r3, r5, r4)
            r2.<init>(r3)
            throw r2
        L23:
            int r3 = r3.intValue()
            int r4 = r5.intValue()
            if (r3 < r4) goto L4f
            goto L4e
        L2e:
            int r3 = r3.intValue()
            int r4 = r5.intValue()
            if (r3 > r4) goto L4f
            goto L4e
        L39:
            int r3 = r3.intValue()
            int r4 = r5.intValue()
            if (r3 <= r4) goto L4f
            goto L4e
        L44:
            int r3 = r3.intValue()
            int r4 = r5.intValue()
            if (r3 >= r4) goto L4f
        L4e:
            return r1
        L4f:
            return r2
        L50:
            boolean r2 = r3.equals(r5)
            r2 = r2 ^ r1
            return r2
        L56:
            boolean r2 = r3.equals(r5)
        L5a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.salesforce.marketingcloud.events.predicates.C20135d.mo57910a(java.lang.Integer, com.salesforce.marketingcloud.events.g$a, java.lang.Integer):boolean");
    }
}
