package kotlin;

import androidx.compose.runtime.AbstractC3050c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Composables.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\"\u0011\u0010\t\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u0011\u0010\r\u001a\u00020\n8G¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m122960d2 = {"", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "Landroidx/compose/runtime/c;", "d", "(Landroidx/compose/runtime/a;I)Landroidx/compose/runtime/c;", "Ln0/w1;", "b", "(Landroidx/compose/runtime/a;I)Ln0/w1;", "currentRecomposeScope", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)I", "currentCompositeKeyHash", "runtime_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n0.i */
/* loaded from: classes.dex */
public final class C53447i {
    @JvmName
    /* renamed from: a */
    public static final int m167445a(InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(524444915, i14, -1, "androidx.compose.runtime.<get-currentCompositeKeyHash> (Composables.kt:228)");
        }
        int iMo12217X = interfaceC3048a.mo12217X();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return iMo12217X;
    }

    @JvmName
    @NotNull
    /* renamed from: b */
    public static final InterfaceC53508w1 m167446b(InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(394957799, i14, -1, "androidx.compose.runtime.<get-currentRecomposeScope> (Composables.kt:196)");
        }
        InterfaceC53508w1 interfaceC53508w1Mo12193L = interfaceC3048a.mo12193L();
        if (interfaceC53508w1Mo12193L == null) {
            throw new IllegalStateException("no recompose scope found");
        }
        interfaceC3048a.mo12226b(interfaceC53508w1Mo12193L);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC53508w1Mo12193L;
    }

    @PublishedApi
    /* renamed from: c */
    public static final void m167447c() {
        throw new IllegalStateException("Invalid applier");
    }

    @NotNull
    /* renamed from: d */
    public static final AbstractC3050c m167448d(InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1165786124, i14, -1, "androidx.compose.runtime.rememberCompositionContext (Composables.kt:484)");
        }
        AbstractC3050c abstractC3050cMo12265s = interfaceC3048a.mo12265s();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return abstractC3050cMo12265s;
    }
}
