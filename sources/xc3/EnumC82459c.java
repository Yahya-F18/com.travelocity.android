package xc3;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.C18376R;
import kotlin.C72522f;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import p724x1.TextStyle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSMoreInfoTriggerSize.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, m122960d2 = {"Lxc3/c;", "", "Lxc3/b;", "sizes", "<init>", "(Ljava/lang/String;ILxc3/b;)V", "", "bold", "Lx1/v0;", "i", "(ZLandroidx/compose/runtime/a;I)Lx1/v0;", "d", "Lxc3/b;", "b", "()Lxc3/b;", "e", PhoneLaunchActivity.TAG, "g", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: xc3.c */
/* loaded from: classes7.dex */
public final class EnumC82459c {

    /* renamed from: e */
    public static final EnumC82459c f340384e = new EnumC82459c("SMALL", 0, new EGDSMoreInfoSizes(C18376R.dimen.more_info_trigger__small__font_size, C18376R.dimen.more_info_trigger__small__font_line_height, C18376R.dimen.more_info_trigger__small__content__spacing_between, C18376R.dimen.more_info_trigger__small__icon__sizing, C18376R.dimen.more_info_trigger__small__icon_container__sizing_height));

    /* renamed from: f */
    public static final EnumC82459c f340385f = new EnumC82459c("MEDIUM", 1, new EGDSMoreInfoSizes(C18376R.dimen.more_info_trigger__medium__font_size, C18376R.dimen.more_info_trigger__medium__font_line_height, C18376R.dimen.more_info_trigger__medium__content__spacing_between, C18376R.dimen.more_info_trigger__medium__icon__sizing, C18376R.dimen.more_info_trigger__medium__icon_container__sizing_height));

    /* renamed from: g */
    public static final EnumC82459c f340386g = new EnumC82459c("LARGE", 2, new EGDSMoreInfoSizes(C18376R.dimen.more_info_trigger__large__font_size, C18376R.dimen.more_info_trigger__large__font_line_height, C18376R.dimen.more_info_trigger__large__content__spacing_between, C18376R.dimen.more_info_trigger__large__icon__sizing, C18376R.dimen.more_info_trigger__large__icon_container__sizing_height));

    /* renamed from: h */
    public static final /* synthetic */ EnumC82459c[] f340387h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f340388i;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EGDSMoreInfoSizes sizes;

    /* compiled from: EGDSMoreInfoTriggerSize.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: xc3.c$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f340390a;

        static {
            int[] iArr = new int[EnumC82459c.values().length];
            try {
                iArr[EnumC82459c.f340384e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC82459c.f340385f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC82459c.f340386g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f340390a = iArr;
        }
    }

    static {
        EnumC82459c[] enumC82459cArrM260478a = m260478a();
        f340387h = enumC82459cArrM260478a;
        f340388i = EnumEntriesKt.m123683a(enumC82459cArrM260478a);
    }

    public EnumC82459c(String str, int i14, EGDSMoreInfoSizes eGDSMoreInfoSizes) {
        this.sizes = eGDSMoreInfoSizes;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC82459c[] m260478a() {
        return new EnumC82459c[]{f340384e, f340385f, f340386g};
    }

    public static EnumC82459c valueOf(String str) {
        return (EnumC82459c) Enum.valueOf(EnumC82459c.class, str);
    }

    public static EnumC82459c[] values() {
        return (EnumC82459c[]) f340387h.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EGDSMoreInfoSizes getSizes() {
        return this.sizes;
    }

    @NotNull
    /* renamed from: i */
    public final TextStyle m260480i(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        TextStyle textStyleM228525u0;
        interfaceC3048a.mo12271u(-1454918936);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1454918936, i14, -1, "com.expediagroup.egds.components.core.model.moreInfoTrigger.EGDSMoreInfoTriggerSize.textStyle (EGDSMoreInfoTriggerSize.kt:37)");
        }
        int i15 = a.f340390a[ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(-27949220);
            if (z14) {
                interfaceC3048a.mo12271u(1938762306);
                textStyleM228525u0 = C72522f.f292892a.m228523t0(interfaceC3048a, C72522f.f292893b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(1938764613);
                textStyleM228525u0 = C72522f.f292892a.m228525u0(interfaceC3048a, C72522f.f292893b);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
        } else if (i15 == 2) {
            interfaceC3048a.mo12271u(-27760678);
            if (z14) {
                interfaceC3048a.mo12271u(1938768387);
                textStyleM228525u0 = C72522f.f292892a.m228519r0(interfaceC3048a, C72522f.f292893b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(1938770726);
                textStyleM228525u0 = C72522f.f292892a.m228521s0(interfaceC3048a, C72522f.f292893b);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 3) {
                interfaceC3048a.mo12271u(1938702559);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(-27571268);
            if (z14) {
                interfaceC3048a.mo12271u(1938774498);
                textStyleM228525u0 = C72522f.f292892a.m228515p0(interfaceC3048a, C72522f.f292893b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(1938776805);
                textStyleM228525u0 = C72522f.f292892a.m228517q0(interfaceC3048a, C72522f.f292893b);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return textStyleM228525u0;
    }
}
