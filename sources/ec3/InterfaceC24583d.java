package ec3;

import cc3.EnumC7844b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.time.LocalDate;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SelectionState.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0004H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0004H&¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001a¨\u0006\u001e"}, m122960d2 = {"Lec3/d;", "", "Ljava/time/LocalDate;", "date", "", "d", "(Ljava/time/LocalDate;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "", "e", "(Ljava/time/LocalDate;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "isSelected", "i", "(Z)V", PhoneLaunchActivity.TAG, "Lec3/c;", "getSelection", "()Lec3/c;", "selection", "Lcc3/b;", "b", "()Lcc3/b;", "selectionMode", "g", "()Z", "isEndSelected", "h", "isSameDateAsStartAndEndSelected", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ec3.d */
/* loaded from: classes7.dex */
public interface InterfaceC24583d {
    /* renamed from: a */
    boolean mo72599a(@NotNull LocalDate date);

    @NotNull
    /* renamed from: b */
    EnumC7844b mo72600b();

    /* renamed from: c */
    void mo72601c();

    /* renamed from: d */
    boolean mo72602d(@NotNull LocalDate date);

    /* renamed from: e */
    void mo72603e(@NotNull LocalDate date);

    /* renamed from: f */
    void mo72604f(boolean isSelected);

    /* renamed from: g */
    boolean mo72605g();

    @NotNull
    Selection getSelection();

    /* renamed from: h */
    boolean mo72606h();

    /* renamed from: i */
    void mo72607i(boolean isSelected);
}
