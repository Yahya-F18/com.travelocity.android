package ec3;

import cc3.EnumC7844b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EmptySelectionState.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0017\u001a\u00020\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001b\u001a\u00020\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0019\u001a\u0004\b\u0013\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001d¨\u0006!"}, m122960d2 = {"Lec3/b;", "Lec3/d;", "<init>", "()V", "Ljava/time/LocalDate;", "date", "", "d", "(Ljava/time/LocalDate;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "", "e", "(Ljava/time/LocalDate;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "isSelected", "i", "(Z)V", PhoneLaunchActivity.TAG, "Lec3/c;", "b", "Lec3/c;", "getSelection", "()Lec3/c;", "selection", "Lcc3/b;", "Lcc3/b;", "()Lcc3/b;", "selectionMode", "g", "()Z", "isEndSelected", "h", "isSameDateAsStartAndEndSelected", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ec3.b */
/* loaded from: classes7.dex */
public final class C24581b implements InterfaceC24583d {

    /* renamed from: a */
    @NotNull
    public static final C24581b f87576a = new C24581b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Selection selection = new Selection(null, false, 3, null);

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final EnumC7844b selectionMode = EnumC7844b.f40262d;

    @Override // ec3.InterfaceC24583d
    /* renamed from: a */
    public boolean mo72599a(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return false;
    }

    @Override // ec3.InterfaceC24583d
    @NotNull
    /* renamed from: b */
    public EnumC7844b mo72600b() {
        return selectionMode;
    }

    @Override // ec3.InterfaceC24583d
    /* renamed from: d */
    public boolean mo72602d(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return false;
    }

    @Override // ec3.InterfaceC24583d
    /* renamed from: e */
    public void mo72603e(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
    }

    @Override // ec3.InterfaceC24583d
    /* renamed from: g */
    public boolean mo72605g() {
        return false;
    }

    @Override // ec3.InterfaceC24583d
    @NotNull
    public Selection getSelection() {
        return selection;
    }

    @Override // ec3.InterfaceC24583d
    /* renamed from: h */
    public boolean mo72606h() {
        return false;
    }

    @Override // ec3.InterfaceC24583d
    /* renamed from: c */
    public void mo72601c() {
    }

    @Override // ec3.InterfaceC24583d
    /* renamed from: f */
    public void mo72604f(boolean isSelected) {
    }

    @Override // ec3.InterfaceC24583d
    /* renamed from: i */
    public void mo72607i(boolean isSelected) {
    }
}
