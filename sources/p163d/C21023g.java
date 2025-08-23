package p163d;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.C90392z;
import androidx.view.InterfaceC1528w;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: BackHandler.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\nR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u00048G¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Ld/g;", "", "<init>", "()V", "Landroidx/activity/w;", "dispatcherOwner", "Ln0/v1;", "b", "(Landroidx/activity/w;)Ln0/v1;", "Ln0/u1;", "Ln0/u1;", "LocalOnBackPressedDispatcherOwner", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)Landroidx/activity/w;", "current", "activity-compose_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: d.g */
/* loaded from: classes.dex */
public final class C21023g {

    /* renamed from: a */
    @NotNull
    public static final C21023g f72524a = new C21023g();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final AbstractC53500u1<InterfaceC1528w> LocalOnBackPressedDispatcherOwner = C53482q.m167588d(null, a.f72526d, 1, null);

    /* compiled from: BackHandler.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/activity/w;", "g", "()Landroidx/activity/w;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: d.g$a */
    public static final class a extends Lambda implements Function0<InterfaceC1528w> {

        /* renamed from: d */
        public static final a f72526d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC1528w invoke() {
            return null;
        }
    }

    @JvmName
    /* renamed from: a */
    public final InterfaceC1528w m61616a(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-2068013981);
        InterfaceC1528w interfaceC1528wM4833a = (InterfaceC1528w) interfaceC3048a.mo12231e(LocalOnBackPressedDispatcherOwner);
        interfaceC3048a.mo12197N(1680121597);
        if (interfaceC1528wM4833a == null) {
            interfaceC1528wM4833a = C90392z.m4833a((View) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14824k()));
        }
        interfaceC3048a.mo12221Z();
        if (interfaceC1528wM4833a == null) {
            Object baseContext = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    baseContext = null;
                    break;
                }
                if (baseContext instanceof InterfaceC1528w) {
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            interfaceC1528wM4833a = (InterfaceC1528w) baseContext;
        }
        interfaceC3048a.mo12221Z();
        return interfaceC1528wM4833a;
    }

    @NotNull
    /* renamed from: b */
    public final C53504v1<InterfaceC1528w> m61617b(@NotNull InterfaceC1528w dispatcherOwner) {
        return LocalOnBackPressedDispatcherOwner.m167645d(dispatcherOwner);
    }
}
