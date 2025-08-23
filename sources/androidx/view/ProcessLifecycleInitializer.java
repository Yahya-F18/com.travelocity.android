package androidx.view;

import android.content.Context;
import androidx.startup.C4770a;
import androidx.view.C4120n0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p039b8.InterfaceC6142a;

/* compiled from: ProcessLifecycleInitializer.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Landroidx/lifecycle/ProcessLifecycleInitializer;", "Lb8/a;", "Landroidx/lifecycle/x;", "<init>", "()V", "Landroid/content/Context;", "context", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)Landroidx/lifecycle/x;", "", "Ljava/lang/Class;", "dependencies", "()Ljava/util/List;", "lifecycle-process_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements InterfaceC6142a<InterfaceC4149x> {
    @Override // p039b8.InterfaceC6142a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InterfaceC4149x create(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C4770a c4770aM22840e = C4770a.m22840e(context);
        Intrinsics.checkNotNullExpressionValue(c4770aM22840e, "getInstance(context)");
        if (!c4770aM22840e.m22846g(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        C4137t.m18782a(context);
        C4120n0.Companion companion = C4120n0.INSTANCE;
        companion.m18736b(context);
        return companion.m18735a();
    }

    @Override // p039b8.InterfaceC6142a
    @NotNull
    public List<Class<? extends InterfaceC6142a<?>>> dependencies() {
        return C41063f.m123527n();
    }
}
