package com.expedia.bookings.androidcommon.navigation;

import com.expedia.bookings.androidcommon.navigation.ProfileAction;
import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import rw3.C66297w1;

/* compiled from: ProfileAction.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/ProfileAction;", "", "<init>", "()V", "NavigateToProfileScreenAction", "Lcom/expedia/bookings/androidcommon/navigation/ProfileAction$NavigateToProfileScreenAction;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class ProfileAction {
    public static final int $stable = 0;

    /* compiled from: ProfileAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/ProfileAction$NavigateToProfileScreenAction;", "Lcom/expedia/bookings/androidcommon/navigation/ProfileAction;", "<init>", "()V", "Lnw3/d;", "serializer", "()Lnw3/d;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final class NavigateToProfileScreenAction extends ProfileAction {
        public static final int $stable = 0;

        @NotNull
        public static final NavigateToProfileScreenAction INSTANCE = new NavigateToProfileScreenAction();
        private static final /* synthetic */ Lazy<InterfaceC56343d<Object>> $cachedSerializer$delegate = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159890e, new Function0() { // from class: j63.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ProfileAction.NavigateToProfileScreenAction._init_$_anonymous_();
            }
        });

        private NavigateToProfileScreenAction() {
            super(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ InterfaceC56343d _init_$_anonymous_() {
            return new C66297w1("com.expedia.bookings.androidcommon.navigation.ProfileAction.NavigateToProfileScreenAction", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ InterfaceC56343d get$cachedSerializer() {
            return $cachedSerializer$delegate.getValue();
        }

        @NotNull
        public final InterfaceC56343d<NavigateToProfileScreenAction> serializer() {
            return get$cachedSerializer();
        }
    }

    public /* synthetic */ ProfileAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ProfileAction() {
    }
}
