package com.p063eg.shareduicomponents.identity.common;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p191dw.AuthenticateUsingSocialSDKFailureResponse;
import p191dw.InitialAuthFormSubmitFailureResponseFragment;
import p191dw.InitialAuthFormSubmitSuccessResponseFragment;
import p191dw.OnDevicePasswordStorageFailureResponse;
import p251fw.IdentityAccountTakeOverWidgetAction;

/* compiled from: AtoExtension.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001d\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00050\u0000¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00070\u0000¢\u0006\u0004\b\b\u0010\u0004\u001a\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\t0\u0000¢\u0006\u0004\b\n\u0010\u0004¨\u0006\u000b"}, m122960d2 = {"", "Ldw/g7$a;", "Lfw/s0;", "d", "(Ljava/util/List;)Ljava/util/List;", "Ldw/z6$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ldw/a$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ldw/a8$a;", "b", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.eg.shareduicomponents.identity.common.a */
/* loaded from: classes19.dex */
public final class C9260a {
    @NotNull
    /* renamed from: a */
    public static final List<IdentityAccountTakeOverWidgetAction> m36436a(@NotNull List<InitialAuthFormSubmitFailureResponseFragment.AccountTakeOverWidget> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((InitialAuthFormSubmitFailureResponseFragment.AccountTakeOverWidget) it.next()).getIdentityAccountTakeOverWidgetAction());
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: b */
    public static final List<IdentityAccountTakeOverWidgetAction> m36437b(@NotNull List<OnDevicePasswordStorageFailureResponse.AccountTakeOverWidget> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<OnDevicePasswordStorageFailureResponse.AccountTakeOverWidget> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((OnDevicePasswordStorageFailureResponse.AccountTakeOverWidget) it.next()).getIdentityAccountTakeOverWidgetAction());
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: c */
    public static final List<IdentityAccountTakeOverWidgetAction> m36438c(@NotNull List<AuthenticateUsingSocialSDKFailureResponse.AccountTakeOverWidget> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<AuthenticateUsingSocialSDKFailureResponse.AccountTakeOverWidget> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((AuthenticateUsingSocialSDKFailureResponse.AccountTakeOverWidget) it.next()).getIdentityAccountTakeOverWidgetAction());
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: d */
    public static final List<IdentityAccountTakeOverWidgetAction> m36439d(@NotNull List<InitialAuthFormSubmitSuccessResponseFragment.BackButtonATOWidget> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((InitialAuthFormSubmitSuccessResponseFragment.BackButtonATOWidget) it.next()).getIdentityAccountTakeOverWidgetAction());
        }
        return arrayList;
    }
}
