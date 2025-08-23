package mp2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AddButtonState.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lmp2/a;", "", "", "title", "", "enabled", "<init>", "(Ljava/lang/String;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Z)Lmp2/a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mp2.a, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class AddButtonState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String title;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean enabled;

    /* JADX WARN: Multi-variable type inference failed */
    public AddButtonState() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: b */
    public static /* synthetic */ AddButtonState m166368b(AddButtonState addButtonState, String str, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = addButtonState.title;
        }
        if ((i14 & 2) != 0) {
            z14 = addButtonState.enabled;
        }
        return addButtonState.m166369a(str, z14);
    }

    @NotNull
    /* renamed from: a */
    public final AddButtonState m166369a(String title, boolean enabled) {
        return new AddButtonState(title, enabled);
    }

    /* renamed from: c, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddButtonState)) {
            return false;
        }
        AddButtonState addButtonState = (AddButtonState) other;
        return Intrinsics.m123810e(this.title, addButtonState.title) && this.enabled == addButtonState.enabled;
    }

    public int hashCode() {
        String str = this.title;
        return ((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.enabled);
    }

    @NotNull
    public String toString() {
        return "AddButtonState(title=" + this.title + ", enabled=" + this.enabled + ")";
    }

    public AddButtonState(String str, boolean z14) {
        this.title = str;
        this.enabled = z14;
    }

    public /* synthetic */ AddButtonState(String str, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? true : z14);
    }
}
