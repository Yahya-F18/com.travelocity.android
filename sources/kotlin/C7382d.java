package kotlin;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p034b3.C5939h;
import xv3.C84106p;
import xv3.InterfaceC84098n;

/* compiled from: AndroidFontLoader.android.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001c\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0082@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lc2/p0;", "Landroid/content/Context;", "context", "Landroid/graphics/Typeface;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lc2/p0;Landroid/content/Context;)Landroid/graphics/Typeface;", "d", "(Lc2/p0;Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ui-text_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c2.d */
/* loaded from: classes.dex */
public final class C7382d {

    /* compiled from: AndroidFontLoader.android.kt */
    @Metadata(m122959d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"c2/d$a", "Lb3/h$e;", "Landroid/graphics/Typeface;", "typeface", "", "g", "(Landroid/graphics/Typeface;)V", "", "reason", PhoneLaunchActivity.TAG, "(I)V", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: c2.d$a */
    public static final class a extends C5939h.e {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC84098n<Typeface> f38234a;

        /* renamed from: b */
        public final /* synthetic */ ResourceFont f38235b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC84098n<? super Typeface> interfaceC84098n, ResourceFont resourceFont) {
            this.f38234a = interfaceC84098n;
            this.f38235b = resourceFont;
        }

        @Override // p034b3.C5939h.e
        /* renamed from: f */
        public void mo5784f(int reason) {
            this.f38234a.mo106804G(new IllegalStateException("Unable to load font " + this.f38235b + " (reason=" + reason + ')'));
        }

        @Override // p034b3.C5939h.e
        /* renamed from: g */
        public void mo5785g(@NotNull Typeface typeface) {
            this.f38234a.resumeWith(Result.m122974b(typeface));
        }
    }

    /* renamed from: c */
    public static final Typeface m31063c(ResourceFont resourceFont, Context context) throws Resources.NotFoundException {
        Typeface typefaceM26625g = C5939h.m26625g(context, resourceFont.getResId());
        Intrinsics.m123812g(typefaceM26625g);
        return typefaceM26625g;
    }

    /* renamed from: d */
    public static final Object m31064d(ResourceFont resourceFont, Context context, Continuation<? super Typeface> continuation) throws Resources.NotFoundException {
        C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
        c84106p.m264689B();
        C5939h.m26627i(context, resourceFont.getResId(), new a(c84106p, resourceFont), null);
        Object objM264711u = c84106p.m264711u();
        if (objM264711u == C23268a.m68194g()) {
            DebugProbesKt.c(continuation);
        }
        return objM264711u;
    }
}
