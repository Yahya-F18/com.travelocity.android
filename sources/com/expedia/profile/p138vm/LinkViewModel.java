package com.expedia.profile.p138vm;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s33.InterfaceC67891d;
import tc3.AbstractC72106j;

/* compiled from: LinkViewModel.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\nR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\f¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/profile/vm/LinkViewModel;", "Ls33/d;", "Ltc3/j;", "style", "Lkotlin/Function0;", "", "onClick", "<init>", "(Ltc3/j;Lkotlin/jvm/functions/Function0;)V", "component1", "()Ltc3/j;", "component2", "()Lkotlin/jvm/functions/Function0;", "copy", "(Ltc3/j;Lkotlin/jvm/functions/Function0;)Lcom/expedia/profile/vm/LinkViewModel;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ltc3/j;", "getStyle", "Lkotlin/jvm/functions/Function0;", "getOnClick", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class LinkViewModel implements InterfaceC67891d {
    public static final int $stable = AbstractC72106j.f289082j;
    private final Function0<Unit> onClick;

    @NotNull
    private final AbstractC72106j style;

    public LinkViewModel(@NotNull AbstractC72106j style, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(style, "style");
        this.style = style;
        this.onClick = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LinkViewModel copy$default(LinkViewModel linkViewModel, AbstractC72106j abstractC72106j, Function0 function0, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC72106j = linkViewModel.style;
        }
        if ((i14 & 2) != 0) {
            function0 = linkViewModel.onClick;
        }
        return linkViewModel.copy(abstractC72106j, function0);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final AbstractC72106j getStyle() {
        return this.style;
    }

    public final Function0<Unit> component2() {
        return this.onClick;
    }

    @NotNull
    public final LinkViewModel copy(@NotNull AbstractC72106j style, Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(style, "style");
        return new LinkViewModel(style, onClick);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinkViewModel)) {
            return false;
        }
        LinkViewModel linkViewModel = (LinkViewModel) other;
        return Intrinsics.m123810e(this.style, linkViewModel.style) && Intrinsics.m123810e(this.onClick, linkViewModel.onClick);
    }

    @Override // s33.InterfaceC67891d
    public Function0<Unit> getOnClick() {
        return this.onClick;
    }

    @Override // s33.InterfaceC67891d
    @NotNull
    public AbstractC72106j getStyle() {
        return this.style;
    }

    public int hashCode() {
        int iHashCode = this.style.hashCode() * 31;
        Function0<Unit> function0 = this.onClick;
        return iHashCode + (function0 == null ? 0 : function0.hashCode());
    }

    @NotNull
    public String toString() {
        return "LinkViewModel(style=" + this.style + ", onClick=" + this.onClick + ")";
    }
}
