package qt1;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import qt1.InterfaceC63074g;

/* compiled from: UiLinkActionHandler.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u000e*\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lqt1/f;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lke/s3;", "uiLinkAction", "Lkotlin/Function1;", "", "onInternalLinkAction", "b", "(Lke/s3;Lkotlin/jvm/functions/Function1;)V", "Lqt1/g$c;", "Landroid/content/Intent;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqt1/g$c;)Landroid/content/Intent;", "Landroid/content/Context;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qt1.f */
/* loaded from: classes18.dex */
public final class C63073f {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    public C63073f(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* renamed from: a */
    public final Intent m196314a(InterfaceC63074g.Http http) {
        String value = http.getValue();
        if (StringsKt.m130339n0(value)) {
            value = null;
        }
        if (value != null) {
            return new Intent("android.intent.action.VIEW", Uri.parse(http.getValue()));
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m196315b(@org.jetbrains.annotations.NotNull ke.UiLinkAction r5, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super ke.UiLinkAction, kotlin.Unit> r6) {
        /*
            r4 = this;
            java.lang.String r0 = "uiLinkAction"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "onInternalLinkAction"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            ke.s3$b r0 = r5.getResource()
            ke.p4 r0 = r0.getUri()
            qt1.g r0 = qt1.C63075h.m196318a(r0)
            boolean r1 = r0 instanceof qt1.InterfaceC63074g.Email
            r2 = 0
            if (r1 != 0) goto L4c
            boolean r1 = r0 instanceof qt1.InterfaceC63074g.Geo
            if (r1 != 0) goto L4c
            boolean r1 = r0 instanceof qt1.InterfaceC63074g.Http
            if (r1 == 0) goto L36
            md0.uq4 r1 = r5.getTarget()
            md0.uq4 r3 = md0.uq4.f202406g
            if (r1 != r3) goto L32
            qt1.g$c r0 = (qt1.InterfaceC63074g.Http) r0
            android.content.Intent r5 = r4.m196314a(r0)
            goto L4d
        L32:
            r6.invoke(r5)
            goto L4c
        L36:
            boolean r5 = r0 instanceof qt1.InterfaceC63074g.Tel
            if (r5 == 0) goto L4c
            android.content.Intent r5 = new android.content.Intent
            qt1.g$d r0 = (qt1.InterfaceC63074g.Tel) r0
            java.lang.String r6 = r0.getValue()
            android.net.Uri r6 = android.net.Uri.parse(r6)
            java.lang.String r0 = "android.intent.action.DIAL"
            r5.<init>(r0, r6)
            goto L4d
        L4c:
            r5 = r2
        L4d:
            if (r5 == 0) goto L6e
            android.content.Context r4 = r4.context     // Catch: android.content.ActivityNotFoundException -> L57
            p005a3.C0149a.startActivity(r4, r5, r2)     // Catch: android.content.ActivityNotFoundException -> L57
            kotlin.Unit r4 = kotlin.Unit.f159932a     // Catch: android.content.ActivityNotFoundException -> L57
            goto L6e
        L57:
            r4 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "Will be handled in ewe: "
            r5.append(r6)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.String r5 = "UiLinkActionHandler"
            android.util.Log.d(r5, r4)
        L6e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qt1.C63073f.m196315b(ke.s3, kotlin.jvm.functions.Function1):void");
    }
}
