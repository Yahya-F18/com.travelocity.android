package zb3;

import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import fc3.DayState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import ra3.EnumC63921e;
import zb3.InterfaceC87072h;

/* compiled from: EGDSDayCellAttributes.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B|\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0004\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u001d\u0010\u0010\u001a\u0019\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\r¢\u0006\u0002\b\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00048\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b\u001f\u0010\"R#\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b$\u0010\"R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R.\u0010\u0010\u001a\u0019\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\r¢\u0006\u0002\b\u000f8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b#\u0010*¨\u0006+"}, m122960d2 = {"Lzb3/n;", "", "Lzb3/h;", ImageElement.JSON_PROPERTY_ASPECT_RATIO, "Lkotlin/Function1;", "Lfc3/b;", "", "onDayClicked", "", "canClickOnDay", "onDisabledDayClicked", "Lra3/e;", "dayNumberTheme", "Lkotlin/Function2;", "Landroidx/compose/foundation/layout/k;", "Lkotlin/ExtensionFunctionType;", "dayContent", "<init>", "(Lzb3/h;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lra3/e;Lkotlin/jvm/functions/Function4;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lzb3/h;", "()Lzb3/h;", "b", "Lkotlin/jvm/functions/Function1;", "d", "()Lkotlin/jvm/functions/Function1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Lra3/e;", "getDayNumberTheme", "()Lra3/e;", PhoneLaunchActivity.TAG, "Lkotlin/jvm/functions/Function4;", "()Lkotlin/jvm/functions/Function4;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: zb3.n, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSDayCellAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC87072h aspectRatio;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<DayState, Unit> onDayClicked;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<DayState, Boolean> canClickOnDay;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<DayState, Unit> onDisabledDayClicked;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC63921e dayNumberTheme;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function4<InterfaceC2021k, DayState, InterfaceC3048a, Integer, Unit> dayContent;

    /* compiled from: EGDSDayCellAttributes.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lfc3/b;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lfc3/b;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: zb3.n$a */
    public static final class a extends Lambda implements Function1<DayState, Unit> {

        /* renamed from: d */
        public static final a f360028d = new a();

        public a() {
            super(1);
        }

        /* renamed from: a */
        public final void m273319a(@NotNull DayState it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DayState dayState) {
            m273319a(dayState);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSDayCellAttributes.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lfc3/b;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lfc3/b;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: zb3.n$b */
    public static final class b extends Lambda implements Function1<DayState, Boolean> {

        /* renamed from: d */
        public static final b f360029d = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull DayState it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Boolean.TRUE;
        }
    }

    /* compiled from: EGDSDayCellAttributes.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lfc3/b;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lfc3/b;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: zb3.n$c */
    public static final class c extends Lambda implements Function1<DayState, Unit> {

        /* renamed from: d */
        public static final c f360030d = new c();

        public c() {
            super(1);
        }

        /* renamed from: a */
        public final void m273321a(@NotNull DayState it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DayState dayState) {
            m273321a(dayState);
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EGDSDayCellAttributes(@NotNull InterfaceC87072h aspectRatio, @NotNull Function1<? super DayState, Unit> onDayClicked, @NotNull Function1<? super DayState, Boolean> canClickOnDay, @NotNull Function1<? super DayState, Unit> onDisabledDayClicked, @NotNull EnumC63921e dayNumberTheme, @NotNull Function4<? super InterfaceC2021k, ? super DayState, ? super InterfaceC3048a, ? super Integer, Unit> dayContent) {
        Intrinsics.checkNotNullParameter(aspectRatio, "aspectRatio");
        Intrinsics.checkNotNullParameter(onDayClicked, "onDayClicked");
        Intrinsics.checkNotNullParameter(canClickOnDay, "canClickOnDay");
        Intrinsics.checkNotNullParameter(onDisabledDayClicked, "onDisabledDayClicked");
        Intrinsics.checkNotNullParameter(dayNumberTheme, "dayNumberTheme");
        Intrinsics.checkNotNullParameter(dayContent, "dayContent");
        this.aspectRatio = aspectRatio;
        this.onDayClicked = onDayClicked;
        this.canClickOnDay = canClickOnDay;
        this.onDisabledDayClicked = onDisabledDayClicked;
        this.dayNumberTheme = dayNumberTheme;
        this.dayContent = dayContent;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final InterfaceC87072h getAspectRatio() {
        return this.aspectRatio;
    }

    @NotNull
    /* renamed from: b */
    public final Function1<DayState, Boolean> m273315b() {
        return this.canClickOnDay;
    }

    @NotNull
    /* renamed from: c */
    public final Function4<InterfaceC2021k, DayState, InterfaceC3048a, Integer, Unit> m273316c() {
        return this.dayContent;
    }

    @NotNull
    /* renamed from: d */
    public final Function1<DayState, Unit> m273317d() {
        return this.onDayClicked;
    }

    @NotNull
    /* renamed from: e */
    public final Function1<DayState, Unit> m273318e() {
        return this.onDisabledDayClicked;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSDayCellAttributes)) {
            return false;
        }
        EGDSDayCellAttributes eGDSDayCellAttributes = (EGDSDayCellAttributes) other;
        return Intrinsics.m123810e(this.aspectRatio, eGDSDayCellAttributes.aspectRatio) && Intrinsics.m123810e(this.onDayClicked, eGDSDayCellAttributes.onDayClicked) && Intrinsics.m123810e(this.canClickOnDay, eGDSDayCellAttributes.canClickOnDay) && Intrinsics.m123810e(this.onDisabledDayClicked, eGDSDayCellAttributes.onDisabledDayClicked) && this.dayNumberTheme == eGDSDayCellAttributes.dayNumberTheme && Intrinsics.m123810e(this.dayContent, eGDSDayCellAttributes.dayContent);
    }

    public int hashCode() {
        return (((((((((this.aspectRatio.hashCode() * 31) + this.onDayClicked.hashCode()) * 31) + this.canClickOnDay.hashCode()) * 31) + this.onDisabledDayClicked.hashCode()) * 31) + this.dayNumberTheme.hashCode()) * 31) + this.dayContent.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSDayCellAttributes(aspectRatio=" + this.aspectRatio + ", onDayClicked=" + this.onDayClicked + ", canClickOnDay=" + this.canClickOnDay + ", onDisabledDayClicked=" + this.onDisabledDayClicked + ", dayNumberTheme=" + this.dayNumberTheme + ", dayContent=" + this.dayContent + ")";
    }

    public /* synthetic */ EGDSDayCellAttributes(InterfaceC87072h interfaceC87072h, Function1 function1, Function1 function12, Function1 function13, EnumC63921e enumC63921e, Function4 function4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new InterfaceC87072h.a(0.0f, 1, null) : interfaceC87072h, (i14 & 2) != 0 ? a.f360028d : function1, (i14 & 4) != 0 ? b.f360029d : function12, (i14 & 8) != 0 ? c.f360030d : function13, (i14 & 16) != 0 ? EnumC63921e.f254905d : enumC63921e, function4);
    }
}
