package com.expedia.bookings.androidcommon.extensions;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.DialogInterfaceC1561c;
import com.expedia.android.design.component.UDSLink;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.AccessibilityUtil;
import com.expedia.bookings.widget.StarRatingBar;
import com.p063eg.android.p064ui.components.UDSBadge;
import com.p063eg.android.p064ui.components.input.UDSFormField;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;

/* compiled from: ObservableViewExtensions.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\b\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\u000e\u001a\u00020\u0004\"\b\b\u0000\u0010\u000b*\u00020\n*\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a+\u0010\u000e\u001a\u00020\u0004\"\b\b\u0000\u0010\u000b*\u00020\n*\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000e\u0010\u0011\u001a!\u0010\u0013\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00120\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0013\u0010\u0006\u001a)\u0010\u0014\u001a\u00020\u0004\"\b\b\u0000\u0010\u000b*\u00020\n*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0006\u001a\u001f\u0010\u0016\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00150\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u000f\u001a)\u0010\u0017\u001a\u00020\u0004\"\b\b\u0000\u0010\u000b*\u00020\n*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u000f\u001a)\u0010\u0017\u001a\u00020\u0004\"\b\b\u0000\u0010\u000b*\u00020\n*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0017\u0010\u001a\u001a)\u0010\u0017\u001a\u00020\u0004\"\b\b\u0000\u0010\u000b*\u00020\n*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u0017\u0010\u001d\u001a)\u0010\u001e\u001a\u00020\u0007\"\b\b\u0000\u0010\u000b*\u00020\n*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001f\u0010 \u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b \u0010\t\u001a\u001f\u0010!\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b!\u0010\t\u001a)\u0010#\u001a\u00020\u0007\"\b\b\u0000\u0010\u000b*\u00020\n*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\"\u001a\u00020\f¢\u0006\u0004\b#\u0010\u001f\u001a)\u0010$\u001a\u00020\u0004\"\b\b\u0000\u0010\u000b*\u00020\n*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\"\u001a\u00020\f¢\u0006\u0004\b$\u0010\u000f\u001a\u001f\u0010%\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b%\u0010\u0006\u001a\u001f\u0010&\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00150\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b&\u0010\u0006\u001a\u001f\u0010*\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020'0\u00002\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+\u001a\u001f\u0010.\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/¨\u00060"}, m122960d2 = {"Lws3/q;", "", "Landroid/view/View;", "view", "Lxs3/c;", "subscribeVisibility", "(Lws3/q;Landroid/view/View;)Lxs3/c;", "", "subscribeInverseVisibility", "(Lws3/q;Landroid/view/View;)V", "", "T", "Landroid/widget/TextView;", "textview", "subscribeText", "(Lws3/q;Landroid/widget/TextView;)Lxs3/c;", "Lcom/eg/android/ui/components/input/UDSFormField;", "(Lws3/q;Lcom/eg/android/ui/components/input/UDSFormField;)Lxs3/c;", "", "subscribeContentDescription", "subscribeContentDescriptionAccessibleButton", "", "subscribeTextColor", "subscribeTextAndVisibility", "Lcom/expedia/android/design/component/UDSLink;", "udsLink", "(Lws3/q;Lcom/expedia/android/design/component/UDSLink;)Lxs3/c;", "Lcom/eg/android/ui/components/UDSBadge;", "badge", "(Lws3/q;Lcom/eg/android/ui/components/UDSBadge;)Lxs3/c;", "subscribeTextAndVisibilityInvisible", "(Lws3/q;Landroid/widget/TextView;)V", "subscribeVisibilityInvisible", "subscribeInverseVisibilityInvisible", "textView", "subscribeTextAndAccessibleButton", "subscribeTextVisibilityAndAccessibleButton", "subscribeEnabled", "subscribeBackgroundResource", "", "Lcom/expedia/bookings/widget/StarRatingBar;", "ratingBar", "subscribeRating", "(Lws3/q;Lcom/expedia/bookings/widget/StarRatingBar;)Lxs3/c;", "Landroidx/appcompat/app/c;", "alertDialog", "subscribeAlertDialogVisibility", "(Lws3/q;Landroidx/appcompat/app/c;)Lxs3/c;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ObservableViewExtensionsKt {
    @NotNull
    public static final InterfaceC83962c subscribeAlertDialogVisibility(@NotNull AbstractC80849q<Boolean> abstractC80849q, @NotNull final DialogInterfaceC1561c alertDialog) {
        Intrinsics.checkNotNullParameter(abstractC80849q, "<this>");
        Intrinsics.checkNotNullParameter(alertDialog, "alertDialog");
        InterfaceC83962c interfaceC83962cSubscribe = abstractC80849q.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt.subscribeAlertDialogVisibility.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                boolean zBooleanValue = it.booleanValue();
                DialogInterfaceC1561c dialogInterfaceC1561c = alertDialog;
                if (zBooleanValue) {
                    dialogInterfaceC1561c.show();
                } else {
                    dialogInterfaceC1561c.dismiss();
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        return interfaceC83962cSubscribe;
    }

    @NotNull
    public static final InterfaceC83962c subscribeBackgroundResource(@NotNull AbstractC80849q<Integer> abstractC80849q, @NotNull final View view) {
        Intrinsics.checkNotNullParameter(abstractC80849q, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        InterfaceC83962c interfaceC83962cSubscribe = abstractC80849q.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt.subscribeBackgroundResource.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Integer drawable) {
                Intrinsics.checkNotNullParameter(drawable, "drawable");
                view.setBackgroundResource(drawable.intValue());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        return interfaceC83962cSubscribe;
    }

    @NotNull
    public static final InterfaceC83962c subscribeContentDescription(@NotNull AbstractC80849q<String> abstractC80849q, final View view) {
        Intrinsics.checkNotNullParameter(abstractC80849q, "<this>");
        InterfaceC83962c interfaceC83962cSubscribe = abstractC80849q.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt.subscribeContentDescription.1
            @Override // zs3.InterfaceC88517g
            public final void accept(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                View view2 = view;
                if (view2 != null) {
                    view2.setContentDescription(it);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        return interfaceC83962cSubscribe;
    }

    @NotNull
    public static final <T extends CharSequence> InterfaceC83962c subscribeContentDescriptionAccessibleButton(@NotNull AbstractC80849q<T> abstractC80849q, @NotNull final View view) {
        Intrinsics.checkNotNullParameter(abstractC80849q, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        InterfaceC83962c interfaceC83962cSubscribe = abstractC80849q.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt.subscribeContentDescriptionAccessibleButton.1
            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            @Override // zs3.InterfaceC88517g
            public final void accept(CharSequence it) {
                Intrinsics.checkNotNullParameter(it, "it");
                view.setContentDescription(it);
                AccessibilityUtil.appendRoleContDesc(view, it.toString(), C10001R.string.accessibility_cont_desc_role_button);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        return interfaceC83962cSubscribe;
    }

    @NotNull
    public static final InterfaceC83962c subscribeEnabled(@NotNull AbstractC80849q<Boolean> abstractC80849q, @NotNull final View view) {
        Intrinsics.checkNotNullParameter(abstractC80849q, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        InterfaceC83962c interfaceC83962cSubscribe = abstractC80849q.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt.subscribeEnabled.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                view.setEnabled(it.booleanValue());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        return interfaceC83962cSubscribe;
    }

    public static final void subscribeInverseVisibility(@NotNull AbstractC80849q<Boolean> abstractC80849q, @NotNull View view) {
        Intrinsics.checkNotNullParameter(abstractC80849q, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        AbstractC80849q<R> map = abstractC80849q.map(new InterfaceC88525o() { // from class: com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt.subscribeInverseVisibility.1
            @Override // zs3.InterfaceC88525o
            public final Boolean apply(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(!it.booleanValue());
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        subscribeVisibility(map, view);
    }

    public static final void subscribeInverseVisibilityInvisible(@NotNull AbstractC80849q<Boolean> abstractC80849q, @NotNull View view) {
        Intrinsics.checkNotNullParameter(abstractC80849q, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        AbstractC80849q<R> map = abstractC80849q.map(new InterfaceC88525o() { // from class: com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt.subscribeInverseVisibilityInvisible.1
            @Override // zs3.InterfaceC88525o
            public final Boolean apply(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(!it.booleanValue());
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        subscribeVisibilityInvisible(map, view);
    }

    @NotNull
    public static final InterfaceC83962c subscribeRating(@NotNull AbstractC80849q<Float> abstractC80849q, @NotNull final StarRatingBar ratingBar) {
        Intrinsics.checkNotNullParameter(abstractC80849q, "<this>");
        Intrinsics.checkNotNullParameter(ratingBar, "ratingBar");
        InterfaceC83962c interfaceC83962cSubscribe = abstractC80849q.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt.subscribeRating.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Float it) {
                Intrinsics.checkNotNullParameter(it, "it");
                ratingBar.setRating(it.floatValue());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        return interfaceC83962cSubscribe;
    }

    @NotNull
    public static final <T extends CharSequence> InterfaceC83962c subscribeText(@NotNull AbstractC80849q<T> abstractC80849q, final TextView textView) {
        Intrinsics.checkNotNullParameter(abstractC80849q, "<this>");
        InterfaceC83962c interfaceC83962cSubscribe = abstractC80849q.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt.subscribeText.1
            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            @Override // zs3.InterfaceC88517g
            public final void accept(CharSequence it) {
                Intrinsics.checkNotNullParameter(it, "it");
                TextView textView2 = textView;
                if (textView2 != null) {
                    textView2.setText(it);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        return interfaceC83962cSubscribe;
    }

    public static final <T extends CharSequence> void subscribeTextAndAccessibleButton(@NotNull AbstractC80849q<T> abstractC80849q, @NotNull final TextView textView) {
        Intrinsics.checkNotNullParameter(abstractC80849q, "<this>");
        Intrinsics.checkNotNullParameter(textView, "textView");
        abstractC80849q.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt.subscribeTextAndAccessibleButton.1
            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            @Override // zs3.InterfaceC88517g
            public final void accept(CharSequence it) {
                Intrinsics.checkNotNullParameter(it, "it");
                textView.setText(it);
                ViewExtensionsKt.appendRoleContDesc(textView, it.toString(), C10001R.string.accessibility_cont_desc_role_button);
            }
        });
    }

    @NotNull
    public static final <T extends CharSequence> InterfaceC83962c subscribeTextAndVisibility(@NotNull AbstractC80849q<T> abstractC80849q, @NotNull final TextView textview) {
        Intrinsics.checkNotNullParameter(abstractC80849q, "<this>");
        Intrinsics.checkNotNullParameter(textview, "textview");
        InterfaceC83962c interfaceC83962cSubscribe = abstractC80849q.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt.subscribeTextAndVisibility.1
            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            @Override // zs3.InterfaceC88517g
            public final void accept(CharSequence it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (!BoolExtensionsKt.orFalse(Boolean.valueOf(!StringsKt.m130339n0(it.toString())))) {
                    textview.setVisibility(8);
                } else {
                    textview.setText(it);
                    textview.setVisibility(0);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        return interfaceC83962cSubscribe;
    }

    public static final <T extends CharSequence> void subscribeTextAndVisibilityInvisible(@NotNull AbstractC80849q<T> abstractC80849q, @NotNull final TextView textview) {
        Intrinsics.checkNotNullParameter(abstractC80849q, "<this>");
        Intrinsics.checkNotNullParameter(textview, "textview");
        abstractC80849q.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt.subscribeTextAndVisibilityInvisible.1
            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            @Override // zs3.InterfaceC88517g
            public final void accept(CharSequence it) {
                Intrinsics.checkNotNullParameter(it, "it");
                textview.setText(it);
            }
        });
        AbstractC80849q<R> map = abstractC80849q.map(new InterfaceC88525o() { // from class: com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt.subscribeTextAndVisibilityInvisible.2
            /* JADX WARN: Incorrect types in method signature: (TT;)Ljava/lang/Boolean; */
            @Override // zs3.InterfaceC88525o
            public final Boolean apply(CharSequence it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(!StringsKt.m130339n0(it.toString()));
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        subscribeVisibilityInvisible(map, textview);
    }

    @NotNull
    public static final InterfaceC83962c subscribeTextColor(@NotNull AbstractC80849q<Integer> abstractC80849q, @NotNull final TextView textview) {
        Intrinsics.checkNotNullParameter(abstractC80849q, "<this>");
        Intrinsics.checkNotNullParameter(textview, "textview");
        InterfaceC83962c interfaceC83962cSubscribe = abstractC80849q.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt.subscribeTextColor.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Integer it) {
                Intrinsics.checkNotNullParameter(it, "it");
                textview.setTextColor(it.intValue());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        return interfaceC83962cSubscribe;
    }

    @NotNull
    public static final <T extends CharSequence> InterfaceC83962c subscribeTextVisibilityAndAccessibleButton(@NotNull AbstractC80849q<T> abstractC80849q, @NotNull final TextView textView) {
        Intrinsics.checkNotNullParameter(abstractC80849q, "<this>");
        Intrinsics.checkNotNullParameter(textView, "textView");
        abstractC80849q.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt.subscribeTextVisibilityAndAccessibleButton.1
            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            @Override // zs3.InterfaceC88517g
            public final void accept(CharSequence it) {
                Intrinsics.checkNotNullParameter(it, "it");
                textView.setText(it);
                ViewExtensionsKt.appendRoleContDesc(textView, it.toString(), C10001R.string.accessibility_cont_desc_role_button);
            }
        });
        AbstractC80849q<R> map = abstractC80849q.map(new InterfaceC88525o() { // from class: com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt.subscribeTextVisibilityAndAccessibleButton.2
            /* JADX WARN: Incorrect types in method signature: (TT;)Ljava/lang/Boolean; */
            @Override // zs3.InterfaceC88525o
            public final Boolean apply(CharSequence it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(!StringsKt.m130339n0(it));
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return subscribeVisibility(map, textView);
    }

    @NotNull
    public static final InterfaceC83962c subscribeVisibility(@NotNull AbstractC80849q<Boolean> abstractC80849q, final View view) {
        Intrinsics.checkNotNullParameter(abstractC80849q, "<this>");
        InterfaceC83962c interfaceC83962cSubscribe = abstractC80849q.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt.subscribeVisibility.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean visible) {
                Intrinsics.checkNotNullParameter(visible, "visible");
                View view2 = view;
                if (view2 != null) {
                    view2.setVisibility(visible.booleanValue() ? 0 : 8);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        return interfaceC83962cSubscribe;
    }

    public static final void subscribeVisibilityInvisible(@NotNull AbstractC80849q<Boolean> abstractC80849q, @NotNull final View view) {
        Intrinsics.checkNotNullParameter(abstractC80849q, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        abstractC80849q.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt.subscribeVisibilityInvisible.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean visible) {
                Intrinsics.checkNotNullParameter(visible, "visible");
                view.setVisibility(visible.booleanValue() ? 0 : 4);
            }
        });
    }

    @NotNull
    public static final <T extends CharSequence> InterfaceC83962c subscribeText(@NotNull AbstractC80849q<T> abstractC80849q, final UDSFormField uDSFormField) {
        Intrinsics.checkNotNullParameter(abstractC80849q, "<this>");
        InterfaceC83962c interfaceC83962cSubscribe = abstractC80849q.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt.subscribeText.2
            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            @Override // zs3.InterfaceC88517g
            public final void accept(CharSequence it) {
                Intrinsics.checkNotNullParameter(it, "it");
                UDSFormField uDSFormField2 = uDSFormField;
                if (uDSFormField2 != null) {
                    uDSFormField2.setText(it);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        return interfaceC83962cSubscribe;
    }

    @NotNull
    public static final <T extends CharSequence> InterfaceC83962c subscribeTextAndVisibility(@NotNull AbstractC80849q<T> abstractC80849q, @NotNull final UDSLink udsLink) {
        Intrinsics.checkNotNullParameter(abstractC80849q, "<this>");
        Intrinsics.checkNotNullParameter(udsLink, "udsLink");
        InterfaceC83962c interfaceC83962cSubscribe = abstractC80849q.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt.subscribeTextAndVisibility.2
            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            @Override // zs3.InterfaceC88517g
            public final void accept(CharSequence it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (!BoolExtensionsKt.orFalse(Boolean.valueOf(!StringsKt.m130339n0(it.toString())))) {
                    udsLink.setVisibility(8);
                } else {
                    udsLink.setText(it);
                    udsLink.setVisibility(0);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        return interfaceC83962cSubscribe;
    }

    @NotNull
    public static final <T extends CharSequence> InterfaceC83962c subscribeTextAndVisibility(@NotNull AbstractC80849q<T> abstractC80849q, @NotNull final UDSBadge badge) {
        Intrinsics.checkNotNullParameter(abstractC80849q, "<this>");
        Intrinsics.checkNotNullParameter(badge, "badge");
        InterfaceC83962c interfaceC83962cSubscribe = abstractC80849q.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt.subscribeTextAndVisibility.3
            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            @Override // zs3.InterfaceC88517g
            public final void accept(CharSequence it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (StringsKt.m130339n0(it.toString())) {
                    badge.setVisibility(8);
                } else {
                    badge.setText(it.toString());
                    badge.setVisibility(0);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        return interfaceC83962cSubscribe;
    }
}
