package v03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import x03.EnumC81293f3;

/* compiled from: PageLocationProvider.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0013\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0015\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lv03/q;", "Lv03/p;", "<init>", "()V", "", "pageLocationString", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)V", "Lx03/f3;", "b", "()Lx03/f3;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "Lx03/f3;", "getCurrentPageLocation", "setCurrentPageLocation", "(Lx03/f3;)V", "currentPageLocation", "Z", "isLocationChanged", "setLocationChanged", "(Z)V", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: v03.q */
/* loaded from: classes3.dex */
public final class C77011q implements InterfaceC77010p {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public EnumC81293f3 currentPageLocation = EnumC81293f3.f335733l;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean isLocationChanged = true;

    @Override // v03.InterfaceC77010p
    /* renamed from: a */
    public void mo241395a(@NotNull String pageLocationString) {
        Intrinsics.checkNotNullParameter(pageLocationString, "pageLocationString");
        EnumC81293f3 enumC81293f3M257061a = EnumC81293f3.INSTANCE.m257061a(pageLocationString);
        if (enumC81293f3M257061a == EnumC81293f3.f335742u) {
            enumC81293f3M257061a = EnumC81293f3.f335733l;
        }
        this.isLocationChanged = this.currentPageLocation != enumC81293f3M257061a;
        this.currentPageLocation = enumC81293f3M257061a;
    }

    @Override // v03.InterfaceC77010p
    @NotNull
    /* renamed from: b, reason: from getter */
    public EnumC81293f3 getCurrentPageLocation() {
        return this.currentPageLocation;
    }

    @Override // v03.InterfaceC77010p
    /* renamed from: c */
    public boolean mo241397c() {
        return this.isLocationChanged || this.currentPageLocation == EnumC81293f3.f335729h;
    }
}
