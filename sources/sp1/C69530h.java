package sp1;

import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: CoachMarkStateController.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B=\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0017R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019R\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Lsp1/h;", "", "Lsp1/f;", "initialValue", "Lsp1/e;", "position", "", "dismissOnClickOutside", "Lkotlin/Function1;", "", "onStateChanged", "<init>", "(Lsp1/f;Lsp1/e;ZLkotlin/jvm/functions/Function1;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsp1/e;", "e", "()Lsp1/e;", "b", "Z", "d", "()Z", "Lkotlin/jvm/functions/Function1;", "Law3/e0;", "Law3/e0;", "_state", "Law3/s0;", "Law3/s0;", PhoneLaunchActivity.TAG, "()Law3/s0;", "state", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sp1.h */
/* loaded from: classes18.dex */
public final class C69530h {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final EnumC69527e position;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean dismissOnClickOutside;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function1<EnumC69528f, Unit> onStateChanged;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<EnumC69528f> _state;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<EnumC69528f> state;

    public C69530h() {
        this(null, null, false, null, 15, null);
    }

    /* renamed from: b */
    public static final Unit m217152b(EnumC69528f it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: c */
    public final void m217153c() {
        EnumC69528f value;
        EnumC69528f enumC69528f;
        InterfaceC5597e0<EnumC69528f> interfaceC5597e0 = this._state;
        do {
            value = interfaceC5597e0.getValue();
            Function1<EnumC69528f, Unit> function1 = this.onStateChanged;
            enumC69528f = EnumC69528f.f278680d;
            function1.invoke(enumC69528f);
        } while (!interfaceC5597e0.compareAndSet(value, enumC69528f));
    }

    /* renamed from: d, reason: from getter */
    public final boolean getDismissOnClickOutside() {
        return this.dismissOnClickOutside;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final EnumC69527e getPosition() {
        return this.position;
    }

    @NotNull
    /* renamed from: f */
    public final InterfaceC5625s0<EnumC69528f> m217156f() {
        return this.state;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C69530h(@NotNull EnumC69528f initialValue, @NotNull EnumC69527e position, boolean z14, @NotNull Function1<? super EnumC69528f, Unit> onStateChanged) {
        Intrinsics.checkNotNullParameter(initialValue, "initialValue");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(onStateChanged, "onStateChanged");
        this.position = position;
        this.dismissOnClickOutside = z14;
        this.onStateChanged = onStateChanged;
        InterfaceC5597e0<EnumC69528f> interfaceC5597e0M25784a = C5629u0.m25784a(initialValue);
        this._state = interfaceC5597e0M25784a;
        this.state = C5608k.m25678b(interfaceC5597e0M25784a);
    }

    public /* synthetic */ C69530h(EnumC69528f enumC69528f, EnumC69527e enumC69527e, boolean z14, Function1 function1, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? EnumC69528f.f278680d : enumC69528f, (i14 & 2) != 0 ? EnumC69527e.f278676d : enumC69527e, (i14 & 4) != 0 ? false : z14, (i14 & 8) != 0 ? new Function1() { // from class: sp1.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C69530h.m217152b((EnumC69528f) obj);
            }
        } : function1);
    }
}
