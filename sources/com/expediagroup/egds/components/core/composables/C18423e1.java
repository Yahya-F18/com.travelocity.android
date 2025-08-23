package com.expediagroup.egds.components.core.composables;

import android.content.Context;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p265g9.C29136b;
import p265g9.InterfaceC29139e;
import p283h9.C31572w;
import qb3.C62187a;

/* compiled from: EGDSImage.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expediagroup/egds/components/core/composables/e1;", "Lqb3/a;", "Lg9/e;", "Landroid/content/Context;", "<init>", "()V", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: com.expediagroup.egds.components.core.composables.e1 */
/* loaded from: classes7.dex */
public final class C18423e1 extends C62187a<InterfaceC29139e, Context> {

    /* renamed from: c */
    @NotNull
    public static final C18423e1 f56659c = new C18423e1();

    /* compiled from: EGDSImage.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroid/content/Context;", "it", "Lg9/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)Lg9/e;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.e1$a */
    public static final class a extends Lambda implements Function1<Context, InterfaceC29139e> {

        /* renamed from: d */
        public static final a f56660d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC29139e invoke(@NotNull Context it) {
            Intrinsics.checkNotNullParameter(it, "it");
            Context applicationContext = it.getApplicationContext();
            Intrinsics.m123812g(applicationContext);
            InterfaceC29139e.a aVar = new InterfaceC29139e.a(applicationContext);
            C29136b.a aVar2 = new C29136b.a();
            aVar2.m86725a(new C31572w.b(false, 1, null));
            return aVar.m86762d(aVar2.m86730f()).m86760b();
        }
    }

    public C18423e1() {
        super(a.f56660d);
    }
}
