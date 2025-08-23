package com.expedia.cars.utils;

import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;

/* compiled from: ResourceExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0003\u001a\u0004\u0018\u00010\u0002*\u00020\u00002\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a+\u0010\u0003\u001a\u00020\u0002*\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0001\u0010\u0005\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0003\u0010\u0006\u001a\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u0002*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0003\u0010\t¨\u0006\n"}, m122960d2 = {"", "missingPrefix", "", "toLocalResId", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;II)Ljava/lang/Integer;", "fallbackResourceId", "(Ljava/lang/String;Ljava/lang/String;ILandroidx/compose/runtime/a;II)I", "Landroid/content/Context;", "context", "(Ljava/lang/String;Landroid/content/Context;)Ljava/lang/Integer;", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class ResourceExtensionsKt {
    public static final Integer toLocalResId(@NotNull String str, String str2, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        interfaceC3048a.mo12271u(-1661831713);
        Integer localResId = null;
        if ((i15 & 1) != 0) {
            str2 = null;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1661831713, i14, -1, "com.expedia.cars.utils.toLocalResId (ResourceExtensions.kt:18)");
        }
        Integer localResId2 = toLocalResId(str, (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()));
        if (localResId2 != null) {
            localResId = localResId2;
        } else if (str2 != null) {
            localResId = toLocalResId(str2 + str, (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()));
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return localResId;
    }

    public static final int toLocalResId(String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        interfaceC3048a.mo12271u(-335020862);
        if ((i16 & 1) != 0) {
            str2 = null;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-335020862, i15, -1, "com.expedia.cars.utils.toLocalResId (ResourceExtensions.kt:36)");
        }
        if (str == null) {
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return i14;
        }
        Integer localResId = toLocalResId(str, str2, interfaceC3048a, i15 & WebSocketProtocol.PAYLOAD_SHORT, 0);
        if (localResId != null) {
            i14 = localResId.intValue();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return i14;
    }

    private static final Integer toLocalResId(String str, Context context) {
        Integer numValueOf = Integer.valueOf(context.getResources().getIdentifier(str, CarConstants.KEY_DRAWABLE, context.getPackageName()));
        if (numValueOf.intValue() != 0) {
            return numValueOf;
        }
        return null;
    }
}
