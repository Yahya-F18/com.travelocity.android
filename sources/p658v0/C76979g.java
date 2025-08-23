package p658v0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ThreadMap.jvm.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0017R\u001c\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lv0/g;", "", "", "size", "", C20312i.a.f69511n, "", "values", "<init>", "(I[J[Ljava/lang/Object;)V", "", Element.JSON_PROPERTY_KEY, "b", "(J)Ljava/lang/Object;", "value", "", "d", "(JLjava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(JLjava/lang/Object;)Lv0/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)I", "I", "[J", "[Ljava/lang/Object;", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v0.g */
/* loaded from: classes.dex */
public final class C76979g {

    /* renamed from: a, reason: from kotlin metadata */
    public final int size;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final long[] keys;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Object[] values;

    public C76979g(int i14, @NotNull long[] jArr, @NotNull Object[] objArr) {
        this.size = i14;
        this.keys = jArr;
        this.values = objArr;
    }

    /* renamed from: a */
    public final int m241327a(long key) {
        int i14 = this.size - 1;
        if (i14 != -1) {
            int i15 = 0;
            if (i14 != 0) {
                while (i15 <= i14) {
                    int i16 = (i15 + i14) >>> 1;
                    long j14 = this.keys[i16] - key;
                    if (j14 < 0) {
                        i15 = i16 + 1;
                    } else {
                        if (j14 <= 0) {
                            return i16;
                        }
                        i14 = i16 - 1;
                    }
                }
                return -(i15 + 1);
            }
            long j15 = this.keys[0];
            if (j15 == key) {
                return 0;
            }
            if (j15 > key) {
                return -2;
            }
        }
        return -1;
    }

    /* renamed from: b */
    public final Object m241328b(long key) {
        int iM241327a = m241327a(key);
        if (iM241327a >= 0) {
            return this.values[iM241327a];
        }
        return null;
    }

    @NotNull
    /* renamed from: c */
    public final C76979g m241329c(long key, Object value) {
        int i14 = this.size;
        int i15 = 0;
        int i16 = 0;
        for (Object obj : this.values) {
            if (obj != null) {
                i16++;
            }
        }
        int i17 = i16 + 1;
        long[] jArr = new long[i17];
        Object[] objArr = new Object[i17];
        if (i17 > 1) {
            int i18 = 0;
            while (true) {
                if (i15 >= i17 || i18 >= i14) {
                    break;
                }
                long j14 = this.keys[i18];
                Object obj2 = this.values[i18];
                if (j14 > key) {
                    jArr[i15] = key;
                    objArr[i15] = value;
                    i15++;
                    break;
                }
                if (obj2 != null) {
                    jArr[i15] = j14;
                    objArr[i15] = obj2;
                    i15++;
                }
                i18++;
            }
            if (i18 == i14) {
                jArr[i16] = key;
                objArr[i16] = value;
            } else {
                while (i15 < i17) {
                    long j15 = this.keys[i18];
                    Object obj3 = this.values[i18];
                    if (obj3 != null) {
                        jArr[i15] = j15;
                        objArr[i15] = obj3;
                        i15++;
                    }
                    i18++;
                }
            }
        } else {
            jArr[0] = key;
            objArr[0] = value;
        }
        return new C76979g(i17, jArr, objArr);
    }

    /* renamed from: d */
    public final boolean m241330d(long key, Object value) {
        int iM241327a = m241327a(key);
        if (iM241327a < 0) {
            return false;
        }
        this.values[iM241327a] = value;
        return true;
    }
}
