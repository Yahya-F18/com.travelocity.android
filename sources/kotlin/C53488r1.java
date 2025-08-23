package kotlin;

import androidx.compose.runtime.C3049b;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SlotTable.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Ln0/r1;", "", "", "", "list", "<init>", "(Ljava/util/List;)V", "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)V", "", "b", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()I", "d", "Ljava/util/List;", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n0.r1 */
/* loaded from: classes.dex */
public final class C53488r1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<Integer> list;

    public C53488r1(@NotNull List<Integer> list) {
        this.list = list;
    }

    /* renamed from: a */
    public final void m167605a(int value) {
        if (!this.list.isEmpty()) {
            if (this.list.get(0).intValue() == value) {
                return;
            }
            if (this.list.get(r0.size() - 1).intValue() == value) {
                return;
            }
        }
        int size = this.list.size();
        this.list.add(Integer.valueOf(value));
        while (size > 0) {
            int i14 = ((size + 1) >>> 1) - 1;
            int iIntValue = this.list.get(i14).intValue();
            if (value <= iIntValue) {
                break;
            }
            this.list.set(size, Integer.valueOf(iIntValue));
            size = i14;
        }
        this.list.set(size, Integer.valueOf(value));
    }

    /* renamed from: b */
    public final boolean m167606b() {
        return !this.list.isEmpty();
    }

    /* renamed from: c */
    public final int m167607c() {
        return ((Number) CollectionsKt.m123361v0(this.list)).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public final int m167608d() {
        int iIntValue;
        if (!(this.list.size() > 0)) {
            C3049b.m12491s("Set is empty");
        }
        int iIntValue2 = this.list.get(0).intValue();
        while (!this.list.isEmpty() && this.list.get(0).intValue() == iIntValue2) {
            List<Integer> list = this.list;
            list.set(0, CollectionsKt.m123304G0(list));
            List<Integer> list2 = this.list;
            list2.remove(list2.size() - 1);
            int size = this.list.size();
            int size2 = this.list.size() >>> 1;
            int i14 = 0;
            while (i14 < size2) {
                int iIntValue3 = this.list.get(i14).intValue();
                int i15 = (i14 + 1) * 2;
                int i16 = i15 - 1;
                int iIntValue4 = this.list.get(i16).intValue();
                if (i15 >= size || (iIntValue = this.list.get(i15).intValue()) <= iIntValue4) {
                    if (iIntValue4 > iIntValue3) {
                        this.list.set(i14, Integer.valueOf(iIntValue4));
                        this.list.set(i16, Integer.valueOf(iIntValue3));
                        i14 = i16;
                    }
                } else if (iIntValue > iIntValue3) {
                    this.list.set(i14, Integer.valueOf(iIntValue));
                    this.list.set(i15, Integer.valueOf(iIntValue3));
                    i14 = i15;
                }
            }
        }
        return iIntValue2;
    }

    public /* synthetic */ C53488r1(List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new ArrayList() : list);
    }
}
