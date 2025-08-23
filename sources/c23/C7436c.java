package c23;

import aw3.InterfaceC5595d0;
import b23.AbstractC5920q0;
import b23.LaunchWebViewAction;
import c23.AbstractC7438e;
import c23.AbstractC7439f;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavigationRouter.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a>\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005H\u0086@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"", "url", "Law3/d0;", "Lc23/b;", "navigationState", "Lkotlin/Function1;", "Lb23/q0;", "", "actionHandler", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Law3/d0;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: c23.c */
/* loaded from: classes3.dex */
public final class C7436c {
    /* renamed from: a */
    public static final Object m31242a(@NotNull String str, @NotNull InterfaceC5595d0<C7435b> interfaceC5595d0, Function1<? super AbstractC5920q0, Unit> function1, @NotNull Continuation<? super Unit> continuation) {
        if (StringsKt.m130301U(str, AbstractC7439f.b.f38448b.getRoute(), false, 2, null)) {
            Object objEmit = interfaceC5595d0.emit(new C7435b(null, AbstractC7438e.e.f38442b, false, null, null, null, 61, null), continuation);
            return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
        }
        if (StringsKt.m130301U(str, AbstractC7439f.c.f38449b.getRoute(), false, 2, null)) {
            Object objEmit2 = interfaceC5595d0.emit(new C7435b(null, AbstractC7438e.f.f38444b, false, null, null, null, 61, null), continuation);
            return objEmit2 == C23268a.m68194g() ? objEmit2 : Unit.f159932a;
        }
        if (StringsKt.m130301U(str, AbstractC7439f.a.f38447b.getRoute(), false, 2, null)) {
            Object objEmit3 = interfaceC5595d0.emit(new C7435b(null, AbstractC7438e.a.f38436b, false, null, null, null, 61, null), continuation);
            return objEmit3 == C23268a.m68194g() ? objEmit3 : Unit.f159932a;
        }
        if (function1 != null) {
            function1.invoke(new LaunchWebViewAction(str));
        }
        return Unit.f159932a;
    }
}
