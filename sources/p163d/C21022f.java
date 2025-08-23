package p163d;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p224f.InterfaceC26146d;

/* compiled from: ActivityResultRegistry.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u00058G¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"Ld/f;", "", "<init>", "()V", "Ln0/u1;", "Lf/d;", "b", "Ln0/u1;", "LocalComposition", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)Lf/d;", "current", "activity-compose_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: d.f */
/* loaded from: classes.dex */
public final class C21022f {

    /* renamed from: a */
    @NotNull
    public static final C21022f f72521a = new C21022f();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final AbstractC53500u1<InterfaceC26146d> LocalComposition = C53482q.m167588d(null, a.f72523d, 1, null);

    /* compiled from: ActivityResultRegistry.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lf/d;", "g", "()Lf/d;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: d.f$a */
    public static final class a extends Lambda implements Function0<InterfaceC26146d> {

        /* renamed from: d */
        public static final a f72523d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC26146d invoke() {
            return null;
        }
    }

    @JvmName
    /* renamed from: a */
    public final InterfaceC26146d m61614a(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1418020823);
        InterfaceC26146d interfaceC26146d = (InterfaceC26146d) interfaceC3048a.mo12231e(LocalComposition);
        if (interfaceC26146d == null) {
            Object baseContext = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    baseContext = null;
                    break;
                }
                if (baseContext instanceof InterfaceC26146d) {
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            interfaceC26146d = (InterfaceC26146d) baseContext;
        }
        interfaceC3048a.mo12221Z();
        return interfaceC26146d;
    }
}
