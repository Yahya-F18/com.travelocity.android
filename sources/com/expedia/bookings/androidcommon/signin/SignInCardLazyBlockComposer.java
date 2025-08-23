package com.expedia.bookings.androidcommon.signin;

import com.expedia.bookings.androidcommon.template.block.composer.SimpleLazyListComposer;
import com.expedia.bookings.androidcommon.uilistitem.SignInPromptItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SignInCardLazyBlockComposer.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/signin/SignInCardLazyBlockComposer;", "Lcom/expedia/bookings/androidcommon/template/block/composer/SimpleLazyListComposer;", "Lcom/expedia/bookings/androidcommon/uilistitem/SignInPromptItem;", "composer", "Lcom/expedia/bookings/androidcommon/signin/SignInCardBlockComposer;", "<init>", "(Lcom/expedia/bookings/androidcommon/signin/SignInCardBlockComposer;)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class SignInCardLazyBlockComposer extends SimpleLazyListComposer<SignInPromptItem> {
    public static final int $stable = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SignInCardLazyBlockComposer(@NotNull SignInCardBlockComposer composer) {
        super(composer);
        Intrinsics.checkNotNullParameter(composer, "composer");
    }
}
