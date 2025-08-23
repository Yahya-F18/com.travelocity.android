package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: FontVariation.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u001a\u0010\u0016\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lc2/c0;", "", "", "Lc2/b0;", "settings", "<init>", "([Lc2/b0;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Z", "getNeedsDensity$ui_text_release", "()Z", "needsDensity", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c2.c0 */
/* loaded from: classes.dex */
public final class C7381c0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC7379b0> settings;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean needsDensity;

    public C7381c0(@NotNull InterfaceC7379b0... interfaceC7379b0Arr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean z14 = false;
        for (InterfaceC7379b0 interfaceC7379b0 : interfaceC7379b0Arr) {
            String strM31053a = interfaceC7379b0.m31053a();
            Object arrayList = linkedHashMap.get(strM31053a);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(strM31053a, arrayList);
            }
            ((List) arrayList).add(interfaceC7379b0);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.size() != 1) {
                throw new IllegalArgumentException(('\'' + str + "' must be unique. Actual [ [" + CollectionsKt.m123302E0(list, null, null, null, 0, null, null, 63, null) + ']').toString());
            }
            C41068k.m123544E(arrayList2, list);
        }
        ArrayList arrayList3 = new ArrayList(arrayList2);
        this.settings = arrayList3;
        int size = arrayList3.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size) {
                break;
            }
            if (((InterfaceC7379b0) arrayList3.get(i14)).m31054b()) {
                z14 = true;
                break;
            }
            i14++;
        }
        this.needsDensity = z14;
    }

    @NotNull
    /* renamed from: a */
    public final List<InterfaceC7379b0> m31060a() {
        return this.settings;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof C7381c0) && Intrinsics.m123810e(this.settings, ((C7381c0) other).settings);
    }

    public int hashCode() {
        return this.settings.hashCode();
    }
}
