package wr3;

import androidx.view.AbstractC4086d1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;
import p692w4.C78838d;
import tr3.C74083c;

/* compiled from: HiltViewModelExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0005\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000*\u00020\u00072\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"VMF", "Lw4/a;", "Lkotlin/Function1;", "Landroidx/lifecycle/d1;", "callback", "b", "(Lw4/a;Lkotlin/jvm/functions/Function1;)Lw4/a;", "Lw4/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lw4/d;Lkotlin/jvm/functions/Function1;)Lw4/a;", "java_dagger_hilt_android_lifecycle-hilt_view_model_extensions_internal_kt"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmName
/* renamed from: wr3.a */
/* loaded from: classes11.dex */
public final class C80813a {

    /* compiled from: HiltViewModelExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"VMF", "", "kotlin.jvm.PlatformType", "factory", "Landroidx/lifecycle/d1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Landroidx/lifecycle/d1;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: wr3.a$a */
    public static final class a extends Lambda implements Function1<Object, AbstractC4086d1> {

        /* renamed from: d */
        public final /* synthetic */ Function1<VMF, AbstractC4086d1> f333954d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super VMF, ? extends AbstractC4086d1> function1) {
            super(1);
            this.f333954d = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC4086d1 invoke(Object obj) {
            return this.f333954d.invoke(obj);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final <VMF> AbstractC78835a m255717a(@NotNull C78838d c78838d, @NotNull Function1<? super VMF, ? extends AbstractC4086d1> callback) {
        Intrinsics.checkNotNullParameter(c78838d, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AbstractC78835a.b<Function1<Object, AbstractC4086d1>> CREATION_CALLBACK_KEY = C74083c.f299367e;
        Intrinsics.checkNotNullExpressionValue(CREATION_CALLBACK_KEY, "CREATION_CALLBACK_KEY");
        c78838d.m247561c(CREATION_CALLBACK_KEY, new a(callback));
        return c78838d;
    }

    @NotNull
    /* renamed from: b */
    public static final <VMF> AbstractC78835a m255718b(@NotNull AbstractC78835a abstractC78835a, @NotNull Function1<? super VMF, ? extends AbstractC4086d1> callback) {
        Intrinsics.checkNotNullParameter(abstractC78835a, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return m255717a(new C78838d(abstractC78835a), callback);
    }
}
