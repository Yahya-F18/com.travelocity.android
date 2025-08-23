package com.expedia.profile.personalinfo;

import com.expedia.android.design.component.dialog.ContentType;
import com.expedia.android.design.component.dialog.DialogButton;
import com.expedia.android.design.component.dialog.DialogButtonOrientation;
import com.expedia.android.design.component.dialog.DialogButtonStructure;
import com.expedia.android.design.component.dialog.DialogButtonStyle;
import com.expedia.android.design.component.dialog.DialogContent;
import com.expedia.android.design.component.dialog.UDSDialogViewModel;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.sdui.profile.SDUIProfileActions;
import com.expedia.profile.personalinfo.Event;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: ProfileErrorDialogViewModel.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\bR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/profile/personalinfo/ProfileErrorDialogViewModel;", "Lcom/expedia/android/design/component/dialog/UDSDialogViewModel;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/profile/personalinfo/EventHandler;", "eventHandler", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/profile/personalinfo/EventHandler;)V", "Lcom/expedia/profile/personalinfo/EventHandler;", "", "Lcom/expedia/android/design/component/dialog/DialogContent;", "dialogContent", "Ljava/util/List;", "getDialogContent", "()Ljava/util/List;", "Lcom/expedia/android/design/component/dialog/DialogButtonStructure;", "buttonStructure", "Lcom/expedia/android/design/component/dialog/DialogButtonStructure;", "getButtonStructure", "()Lcom/expedia/android/design/component/dialog/DialogButtonStructure;", "Lvt3/b;", "", "dismissSubject", "Lvt3/b;", "getDismissSubject", "()Lvt3/b;", "", "imageUrl", "Ljava/lang/String;", "getImageUrl", "()Ljava/lang/String;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ProfileErrorDialogViewModel implements UDSDialogViewModel {
    public static final int $stable = 8;

    @NotNull
    private final DialogButtonStructure buttonStructure;

    @NotNull
    private final List<DialogContent> dialogContent;

    @NotNull
    private final C78332b<Unit> dismissSubject;

    @NotNull
    private final EventHandler eventHandler;
    private final String imageUrl;

    public ProfileErrorDialogViewModel(@NotNull StringSource stringSource, @NotNull EventHandler eventHandler) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
        this.eventHandler = eventHandler;
        this.dialogContent = C41062e.m123518e(new DialogContent(ContentType.PLAIN, stringSource.fetch(C10001R.string.network_error_dialog_text), false));
        DialogButtonOrientation dialogButtonOrientation = DialogButtonOrientation.HORIZONTAL;
        DialogButtonStyle dialogButtonStyle = DialogButtonStyle.TERTIARY;
        this.buttonStructure = new DialogButtonStructure(dialogButtonOrientation, C41063f.m123530q(new DialogButton(dialogButtonStyle, stringSource.fetch(C10001R.string.network_error_dialog_dismiss_text), null, new Function0() { // from class: com.expedia.profile.personalinfo.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ProfileErrorDialogViewModel.buttonStructure$lambda$0(this.f54794d);
            }
        }), new DialogButton(dialogButtonStyle, stringSource.fetch(C10001R.string.network_error_dialog_try_again_text), null, new Function0() { // from class: com.expedia.profile.personalinfo.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ProfileErrorDialogViewModel.buttonStructure$lambda$1(this.f54795d);
            }
        })));
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.dismissSubject = c78332bM246056c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buttonStructure$lambda$0(ProfileErrorDialogViewModel profileErrorDialogViewModel) {
        C78332b<Unit> dismissSubject = profileErrorDialogViewModel.getDismissSubject();
        Unit unit = Unit.f159932a;
        dismissSubject.onNext(unit);
        return unit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buttonStructure$lambda$1(ProfileErrorDialogViewModel profileErrorDialogViewModel) {
        profileErrorDialogViewModel.eventHandler.takeEvent(new Event.SDUIEvent(new SDUIProfileActions.ReloadAction(null)));
        C78332b<Unit> dismissSubject = profileErrorDialogViewModel.getDismissSubject();
        Unit unit = Unit.f159932a;
        dismissSubject.onNext(unit);
        return unit;
    }

    @Override // com.expedia.android.design.component.dialog.UDSDialogViewModel
    @NotNull
    public DialogButtonStructure getButtonStructure() {
        return this.buttonStructure;
    }

    @Override // com.expedia.android.design.component.dialog.UDSDialogViewModel
    @NotNull
    public List<DialogContent> getDialogContent() {
        return this.dialogContent;
    }

    @Override // com.expedia.android.design.component.dialog.UDSDialogViewModel
    @NotNull
    public C78332b<Unit> getDismissSubject() {
        return this.dismissSubject;
    }

    @Override // com.expedia.android.design.component.dialog.UDSDialogViewModel
    public String getImageUrl() {
        return this.imageUrl;
    }

    @Override // com.expedia.android.design.component.dialog.UDSDialogViewModel
    public void onDialogCancelled() {
        UDSDialogViewModel.DefaultImpls.onDialogCancelled(this);
    }
}
