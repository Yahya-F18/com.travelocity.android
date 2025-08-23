package ih0;

import android.view.View;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gg0.C29929g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xh0.C82989s;
import xh0.InterfaceC82981k;

/* compiled from: GesturesUtils.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001d\u0010\r\u001a\u00020\u0004*\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u0010\u001a\u00020\u0004*\u00020\u000fH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lxh0/k;", "interactionPredicate", "Lxh0/s;", "target", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lxh0/k;Lxh0/s;)Ljava/lang/String;", "", "b", "(Lxh0/k;Ljava/lang/Object;)Ljava/lang/String;", "Landroid/content/Context;", "", "id", "d", "(Landroid/content/Context;I)Ljava/lang/String;", "Landroid/view/View;", "e", "(Landroid/view/View;)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Ljava/lang/String;", "dd-sdk-android-rum_release"}, m122961k = 2, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: ih0.g */
/* loaded from: classes17.dex */
public final class C34613g {
    /* renamed from: a */
    public static final String m103123a(int i14) {
        return "0x" + C29929g.m89300b(i14);
    }

    @NotNull
    /* renamed from: b */
    public static final String m103124b(@NotNull InterfaceC82981k interactionPredicate, @NotNull Object target) {
        Intrinsics.checkNotNullParameter(interactionPredicate, "interactionPredicate");
        Intrinsics.checkNotNullParameter(target, "target");
        String strMo194394a = interactionPredicate.mo194394a(target);
        return (strMo194394a == null || strMo194394a.length() == 0) ? "" : strMo194394a;
    }

    @NotNull
    /* renamed from: c */
    public static final String m103125c(@NotNull InterfaceC82981k interactionPredicate, @NotNull C82989s target) {
        String strM103124b;
        Intrinsics.checkNotNullParameter(interactionPredicate, "interactionPredicate");
        Intrinsics.checkNotNullParameter(target, "target");
        View view = target.m261967b().get();
        if (view != null && (strM103124b = m103124b(interactionPredicate, view)) != null) {
            return strM103124b;
        }
        target.m261966a();
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000d  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String m103126d(android.content.Context r0, int r1) {
        /*
            if (r0 == 0) goto Ld
            android.content.res.Resources r0 = r0.getResources()     // Catch: android.content.res.Resources.NotFoundException -> L15
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.getResourceEntryName(r1)     // Catch: android.content.res.Resources.NotFoundException -> L15
            goto Le
        Ld:
            r0 = 0
        Le:
            if (r0 != 0) goto L19
            java.lang.String r0 = m103123a(r1)     // Catch: android.content.res.Resources.NotFoundException -> L15
            return r0
        L15:
            java.lang.String r0 = m103123a(r1)
        L19:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ih0.C34613g.m103126d(android.content.Context, int):java.lang.String");
    }

    @NotNull
    /* renamed from: e */
    public static final String m103127e(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        String canonicalName = view.getClass().getCanonicalName();
        if (canonicalName != null) {
            return canonicalName;
        }
        String simpleName = view.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "this.javaClass.simpleName");
        return simpleName;
    }
}
