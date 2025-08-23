package hr1;

import b41.AdditionalContext;
import b41.EnumC5993f;
import b41.Event;
import b41.Experience;
import b41.Identifiers;
import b41.MapRadiusModeSelected;
import b41.UserInterface;
import c41.EnumC7498f;
import c41.MapRadiusTimeSelected;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.serde.Key;
import d41.EnumC21250f;
import d41.MapRadiusToggleSelected;
import gr1.EnumC30611v;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;
import yq1.DynamicMapEventMetadata;

/* compiled from: ProximityCardEvents.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a%\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a%\u0010\n\u001a\u00020\u0005*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a%\u0010\u000e\u001a\u00020\u0005*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Ltz2/v;", "Lyq1/b;", Key.METADATA, "", "mapRadiusToggle", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ltz2/v;Lyq1/b;Z)V", "Lgr1/v;", "mode", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltz2/v;Lyq1/b;Lgr1/v;)V", "", "time", "b", "(Ltz2/v;Lyq1/b;Ljava/lang/String;)V", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hr1.d */
/* loaded from: classes18.dex */
public final class C32763d {

    /* compiled from: ProximityCardEvents.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr1.d$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f123331a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f123332b;

        static {
            int[] iArr = new int[xx1.values().length];
            try {
                iArr[xx1.f206408l.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[xx1.f206403g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[xx1.f206404h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[xx1.f206405i.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[xx1.f206406j.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[xx1.f206407k.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[xx1.f206409m.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[xx1.f206410n.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f123331a = iArr;
            int[] iArr2 = new int[EnumC30611v.values().length];
            try {
                iArr2[EnumC30611v.f114399d.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[EnumC30611v.f114400e.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            f123332b = iArr2;
        }
    }

    /* renamed from: a */
    public static final void m97240a(@NotNull InterfaceC74590v interfaceC74590v, DynamicMapEventMetadata dynamicMapEventMetadata, @NotNull EnumC30611v mode) {
        EnumC5993f enumC5993f;
        EnumC5993f enumC5993f2;
        String str;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(mode, "mode");
        MapRadiusModeSelected.Companion companion = MapRadiusModeSelected.INSTANCE;
        Event event = new Event(null, "product_map", null, null, dynamicMapEventMetadata != null ? dynamicMapEventMetadata.getActionLocation() : null, null, null, null, 237, null);
        Identifiers identifiers = new Identifiers(null, null, 3, null);
        String pageName = dynamicMapEventMetadata != null ? dynamicMapEventMetadata.getPageName() : null;
        if (pageName == null) {
            pageName = "";
        }
        String str2 = pageName;
        xx1 pageProductLine = dynamicMapEventMetadata != null ? dynamicMapEventMetadata.getPageProductLine() : null;
        switch (pageProductLine == null ? -1 : a.f123331a[pageProductLine.ordinal()]) {
            case 1:
                enumC5993f = EnumC5993f.f31371d;
                enumC5993f2 = enumC5993f;
                break;
            case 2:
                enumC5993f = EnumC5993f.f31375h;
                enumC5993f2 = enumC5993f;
                break;
            case 3:
                enumC5993f = EnumC5993f.f31373f;
                enumC5993f2 = enumC5993f;
                break;
            case 4:
                enumC5993f = EnumC5993f.f31374g;
                enumC5993f2 = enumC5993f;
                break;
            case 5:
                enumC5993f = EnumC5993f.f31372e;
                enumC5993f2 = enumC5993f;
                break;
            case 6:
                enumC5993f = EnumC5993f.f31376i;
                enumC5993f2 = enumC5993f;
                break;
            case 7:
                enumC5993f = EnumC5993f.f31377j;
                enumC5993f2 = enumC5993f;
                break;
            case 8:
                enumC5993f = EnumC5993f.f31379l;
                enumC5993f2 = enumC5993f;
                break;
            default:
                enumC5993f2 = null;
                break;
        }
        MapRadiusModeSelected.a aVarM26756a = companion.m26756a(event, identifiers, new Experience(str2, null, enumC5993f2, null, null, 26, null));
        int i14 = a.f123332b[mode.ordinal()];
        if (i14 == 1) {
            str = "walk";
        } else {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str = "drive";
        }
        InterfaceC74590v.a.m234668b(interfaceC74590v, aVarM26756a.m26754a(new AdditionalContext(new UserInterface(str))).m26755b(), null, 2, null);
    }

    /* renamed from: b */
    public static final void m97241b(@NotNull InterfaceC74590v interfaceC74590v, DynamicMapEventMetadata dynamicMapEventMetadata, @NotNull String time) {
        EnumC7498f enumC7498f;
        EnumC7498f enumC7498f2;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(time, "time");
        MapRadiusTimeSelected.Companion companion = MapRadiusTimeSelected.INSTANCE;
        c41.Event event = new c41.Event(null, "product_map", null, null, dynamicMapEventMetadata != null ? dynamicMapEventMetadata.getActionLocation() : null, null, null, null, 237, null);
        c41.Identifiers identifiers = new c41.Identifiers(null, null, 3, null);
        String pageName = dynamicMapEventMetadata != null ? dynamicMapEventMetadata.getPageName() : null;
        if (pageName == null) {
            pageName = "";
        }
        String str = pageName;
        xx1 pageProductLine = dynamicMapEventMetadata != null ? dynamicMapEventMetadata.getPageProductLine() : null;
        switch (pageProductLine == null ? -1 : a.f123331a[pageProductLine.ordinal()]) {
            case 1:
                enumC7498f = EnumC7498f.f38702d;
                enumC7498f2 = enumC7498f;
                break;
            case 2:
                enumC7498f = EnumC7498f.f38706h;
                enumC7498f2 = enumC7498f;
                break;
            case 3:
                enumC7498f = EnumC7498f.f38704f;
                enumC7498f2 = enumC7498f;
                break;
            case 4:
                enumC7498f = EnumC7498f.f38705g;
                enumC7498f2 = enumC7498f;
                break;
            case 5:
                enumC7498f = EnumC7498f.f38703e;
                enumC7498f2 = enumC7498f;
                break;
            case 6:
                enumC7498f = EnumC7498f.f38707i;
                enumC7498f2 = enumC7498f;
                break;
            case 7:
                enumC7498f = EnumC7498f.f38708j;
                enumC7498f2 = enumC7498f;
                break;
            case 8:
                enumC7498f = EnumC7498f.f38710l;
                enumC7498f2 = enumC7498f;
                break;
            default:
                enumC7498f2 = null;
                break;
        }
        InterfaceC74590v.a.m234668b(interfaceC74590v, companion.m31403a(event, identifiers, new c41.Experience(str, null, enumC7498f2, null, null, 26, null)).m31401a(new c41.AdditionalContext(new c41.UserInterface(time))).m31402b(), null, 2, null);
    }

    /* renamed from: c */
    public static final void m97242c(@NotNull InterfaceC74590v interfaceC74590v, DynamicMapEventMetadata dynamicMapEventMetadata, boolean z14) {
        EnumC21250f enumC21250f;
        EnumC21250f enumC21250f2;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        MapRadiusToggleSelected.Companion companion = MapRadiusToggleSelected.INSTANCE;
        d41.Event event = new d41.Event(null, "product_map", null, null, dynamicMapEventMetadata != null ? dynamicMapEventMetadata.getActionLocation() : null, null, null, null, 237, null);
        d41.Identifiers identifiers = new d41.Identifiers(null, null, 3, null);
        String pageName = dynamicMapEventMetadata != null ? dynamicMapEventMetadata.getPageName() : null;
        if (pageName == null) {
            pageName = "";
        }
        String str = pageName;
        xx1 pageProductLine = dynamicMapEventMetadata != null ? dynamicMapEventMetadata.getPageProductLine() : null;
        switch (pageProductLine == null ? -1 : a.f123331a[pageProductLine.ordinal()]) {
            case 1:
                enumC21250f = EnumC21250f.f73268d;
                enumC21250f2 = enumC21250f;
                break;
            case 2:
                enumC21250f = EnumC21250f.f73272h;
                enumC21250f2 = enumC21250f;
                break;
            case 3:
                enumC21250f = EnumC21250f.f73270f;
                enumC21250f2 = enumC21250f;
                break;
            case 4:
                enumC21250f = EnumC21250f.f73271g;
                enumC21250f2 = enumC21250f;
                break;
            case 5:
                enumC21250f = EnumC21250f.f73269e;
                enumC21250f2 = enumC21250f;
                break;
            case 6:
                enumC21250f = EnumC21250f.f73273i;
                enumC21250f2 = enumC21250f;
                break;
            case 7:
                enumC21250f = EnumC21250f.f73274j;
                enumC21250f2 = enumC21250f;
                break;
            case 8:
                enumC21250f = EnumC21250f.f73276l;
                enumC21250f2 = enumC21250f;
                break;
            default:
                enumC21250f2 = null;
                break;
        }
        InterfaceC74590v.a.m234668b(interfaceC74590v, companion.m62399a(event, identifiers, new d41.Experience(str, null, enumC21250f2, null, null, 26, null)).m62397a(new d41.AdditionalContext(new d41.UserInterface(z14 ? "on" : "off"))).m62398b(), null, 2, null);
    }
}
