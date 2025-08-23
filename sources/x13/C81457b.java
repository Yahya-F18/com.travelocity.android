package x13;

import a13.InterfaceC0113a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import d23.InterfaceC21200b;
import d23.InterfaceC21201c;
import d23.InterfaceC21205g;
import d23.InterfaceC21207i;
import j03.InterfaceC35906e;
import k13.C38616b;
import k13.InterfaceC38615a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import v03.InterfaceC76995a;
import v03.InterfaceC76997c;
import v03.InterfaceC77012r;
import v03.InterfaceC77015u;

/* compiled from: DIUIModule.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003Jk\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lx13/b;", "", "<init>", "()V", "La13/a;", "socialModule", "Lj03/e;", "networkingModule", "Lv03/a;", "analyticsProvider", "Lv03/c;", "clickStreamAnalyticsProvider", "Lv03/r;", "telemetryProvider", "Ld23/g;", "trustWidgetProvider", "Ld23/i;", "performanceTrackerProvider", "Lv03/u;", "experimentProvider", "Ld23/c;", "sharedUIProvider", "Ld23/b;", "migrationProvider", "Lk13/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(La13/a;Lj03/e;Lv03/a;Lv03/c;Lv03/r;Ld23/g;Ld23/i;Lv03/u;Ld23/c;Ld23/b;)Lk13/a;", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: x13.b */
/* loaded from: classes3.dex */
public final class C81457b {
    @NotNull
    /* renamed from: a */
    public final InterfaceC38615a m257924a(@NotNull InterfaceC0113a socialModule, @NotNull InterfaceC35906e networkingModule, InterfaceC76995a analyticsProvider, InterfaceC76997c clickStreamAnalyticsProvider, InterfaceC77012r telemetryProvider, InterfaceC21205g trustWidgetProvider, InterfaceC21207i performanceTrackerProvider, InterfaceC77015u experimentProvider, @NotNull InterfaceC21201c sharedUIProvider, @NotNull InterfaceC21200b migrationProvider) {
        Intrinsics.checkNotNullParameter(socialModule, "socialModule");
        Intrinsics.checkNotNullParameter(networkingModule, "networkingModule");
        Intrinsics.checkNotNullParameter(sharedUIProvider, "sharedUIProvider");
        Intrinsics.checkNotNullParameter(migrationProvider, "migrationProvider");
        return new C38616b(socialModule, networkingModule, analyticsProvider, clickStreamAnalyticsProvider, telemetryProvider, trustWidgetProvider, performanceTrackerProvider, experimentProvider, sharedUIProvider, migrationProvider);
    }
}
