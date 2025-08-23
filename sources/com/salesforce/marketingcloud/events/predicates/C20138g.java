package com.salesforce.marketingcloud.events.predicates;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.events.C20129g;
import java.util.Locale;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.events.predicates.g */
/* loaded from: classes11.dex */
public class C20138g extends AbstractC20139h<String> {

    /* renamed from: com.salesforce.marketingcloud.events.predicates.g$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f68656a;

        static {
            int[] iArr = new int[C20129g.a.values().length];
            f68656a = iArr;
            try {
                iArr[C20129g.a.f68625a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f68656a[C20129g.a.f68626b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f68656a[C20129g.a.f68631g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C20138g(Object obj, @NonNull C20129g.a aVar, Object obj2) {
        super(obj, aVar, obj2);
    }

    @Override // com.salesforce.marketingcloud.events.predicates.AbstractC20139h
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public String mo57909a(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj != null) {
            return String.valueOf(obj);
        }
        return null;
    }

    @Override // com.salesforce.marketingcloud.events.predicates.AbstractC20139h
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo57910a(String str, @NonNull C20129g.a aVar, String str2) throws UnsupportedOperationException {
        if (str == null || str2 == null) {
            return false;
        }
        int i14 = a.f68656a[aVar.ordinal()];
        if (i14 == 1) {
            return str.equalsIgnoreCase(str2);
        }
        if (i14 == 2) {
            return !str.equalsIgnoreCase(str2);
        }
        if (i14 == 3) {
            return str.matches(str2);
        }
        throw new UnsupportedOperationException(String.format(Locale.ENGLISH, "Operator %s not supported for String data types.", aVar));
    }
}
