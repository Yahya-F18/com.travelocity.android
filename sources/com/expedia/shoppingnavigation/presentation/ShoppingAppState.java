package com.expedia.shoppingnavigation.presentation;

import androidx.compose.material.C2749h3;
import com.expedia.data.SnackbarModel;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ShoppingAppState.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00068F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/shoppingnavigation/presentation/ShoppingAppState;", "", "Landroidx/compose/material/h3;", "snackbarHostState", "Lxv3/o0;", "coroutineScope", "Ll2/h;", "snackbarBottomMargin", "<init>", "(Landroidx/compose/material/h3;Lxv3/o0;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lcom/expedia/data/SnackbarModel;", "snackbar", "bottomMargin", "", "showSnackbar-3ABfNKs", "(Lcom/expedia/data/SnackbarModel;F)V", "showSnackbar", "Landroidx/compose/material/h3;", "getSnackbarHostState", "()Landroidx/compose/material/h3;", "Lxv3/o0;", "getCoroutineScope", "()Lxv3/o0;", "<set-?>", "snackbarBottomMargin$delegate", "Ln0/i1;", "getSnackbarBottomMargin-D9Ej5fM", "()F", "setSnackbarBottomMargin-0680j_4", "(F)V", "shopping-navigation_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ShoppingAppState {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC84103o0 coroutineScope;

    /* renamed from: snackbarBottomMargin$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53449i1 snackbarBottomMargin;

    @NotNull
    private final C2749h3 snackbarHostState;

    public /* synthetic */ ShoppingAppState(C2749h3 c2749h3, InterfaceC84103o0 interfaceC84103o0, float f14, DefaultConstructorMarker defaultConstructorMarker) {
        this(c2749h3, interfaceC84103o0, f14);
    }

    /* renamed from: setSnackbarBottomMargin-0680j_4, reason: not valid java name */
    private final void m280066setSnackbarBottomMargin0680j_4(float f14) {
        this.snackbarBottomMargin.setValue(C42759h.m134760k(f14));
    }

    @NotNull
    public final InterfaceC84103o0 getCoroutineScope() {
        return this.coroutineScope;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: getSnackbarBottomMargin-D9Ej5fM, reason: not valid java name */
    public final float m280067getSnackbarBottomMarginD9Ej5fM() {
        return ((C42759h) this.snackbarBottomMargin.getValue()).m134769v();
    }

    @NotNull
    public final C2749h3 getSnackbarHostState() {
        return this.snackbarHostState;
    }

    /* renamed from: showSnackbar-3ABfNKs, reason: not valid java name */
    public final void m280068showSnackbar3ABfNKs(@NotNull SnackbarModel snackbar, float bottomMargin) {
        Intrinsics.checkNotNullParameter(snackbar, "snackbar");
        m280066setSnackbarBottomMargin0680j_4(bottomMargin);
        C84086k.m264625d(this.coroutineScope, null, null, new ShoppingAppState$showSnackbar$1(this, snackbar, null), 3, null);
    }

    private ShoppingAppState(C2749h3 snackbarHostState, InterfaceC84103o0 coroutineScope, float f14) {
        Intrinsics.checkNotNullParameter(snackbarHostState, "snackbarHostState");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.snackbarHostState = snackbarHostState;
        this.coroutineScope = coroutineScope;
        this.snackbarBottomMargin = C53513x2.m167685f(C42759h.m134760k(f14), null, 2, null);
    }
}
