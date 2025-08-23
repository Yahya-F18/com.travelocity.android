package com.expedia.android.design.component.dialog.helper;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSButton;
import com.expedia.android.design.component.dialog.ContentType;
import com.expedia.android.design.component.dialog.DialogButton;
import com.expedia.android.design.component.dialog.DialogButtonOrientation;
import com.expedia.android.design.component.dialog.DialogButtonStructure;
import com.expedia.android.design.component.dialog.DialogContent;
import com.expedia.android.design.component.dialog.UDSDialogViewModel;
import com.expedia.android.design.component.dialog.UDSGridDialogViewModel;
import com.expedia.android.design.component.typography.UDSTypographyListItemHelper;
import com.expediagroup.egds.tokens.C18515R;
import com.p063eg.android.p064ui.components.TextView;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;

/* compiled from: UDSDialogDefaultHelper.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J*\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u000fH\u0016J\u001a\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J(\u0010\u0011\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J \u0010\u0016\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J \u0010\u0017\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J&\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002J2\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00132\u0018\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0\u001d0\u001aH\u0002J\u001a\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016¨\u0006!"}, m122960d2 = {"Lcom/expedia/android/design/component/dialog/helper/UDSDialogDefaultHelper;", "Lcom/expedia/android/design/component/dialog/helper/UDSDialogHelper;", "<init>", "()V", "buildDialog", "", "mainContainer", "Landroid/widget/LinearLayout;", "inflater", "Landroid/view/LayoutInflater;", "customView", "Landroid/view/View;", "viewModel", "Lcom/expedia/android/design/component/dialog/UDSDialogViewModel;", "buildGridDialog", "Lcom/expedia/android/design/component/dialog/UDSGridDialogViewModel;", "addCustomViewToMainContainerIfApplicable", "setupButtons", "context", "Landroid/content/Context;", "buttonStructure", "Lcom/expedia/android/design/component/dialog/DialogButtonStructure;", "makeVerticalLayout", "makeHorizontalLayout", "addTextContent", "dialogContent", "", "Lcom/expedia/android/design/component/dialog/DialogContent;", "addGridTextContent", "Lkotlin/Pair;", "loadImageIfApplicable", "imageUrl", "", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public class UDSDialogDefaultHelper implements UDSDialogHelper {

    /* compiled from: UDSDialogDefaultHelper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DialogButtonOrientation.values().length];
            try {
                iArr[DialogButtonOrientation.VERTICAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DialogButtonOrientation.HORIZONTAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final void addCustomViewToMainContainerIfApplicable(LinearLayout mainContainer, View customView) {
        if (customView != null) {
            ((LinearLayout) mainContainer.findViewById(C9671R.id.dialog_content_container)).addView(customView);
        }
    }

    private final void addGridTextContent(LinearLayout mainContainer, Context context, List<Pair<DialogContent, DialogContent>> dialogContent) throws Resources.NotFoundException {
        LinearLayout linearLayout = (LinearLayout) mainContainer.findViewById(C9671R.id.dialog_content_container);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C18515R.dimen.spacing__2x);
        Iterator<T> it = dialogContent.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            LinearLayout linearLayout2 = new LinearLayout(context, null);
            linearLayout2.setOrientation(0);
            if (((DialogContent) pair.m122970e()).getType() == ContentType.BULLET) {
                UDSTypographyListItemHelper.INSTANCE.addBulletView(((DialogContent) pair.m122970e()).getType().getColor(), linearLayout2);
            }
            TextView textView = new TextView(context);
            textView.setTextIsSelectable(((DialogContent) pair.m122970e()).getSelectable());
            textView.setText(((DialogContent) pair.m122970e()).getText());
            textView.setTextColor(C0149a.getColor(context, ((DialogContent) pair.m122970e()).getType().getColor()));
            textView.setTypefaceByStyle(((DialogContent) pair.m122970e()).getType().getType());
            textView.setTextSize(0, textView.getResources().getDimension(((DialogContent) pair.m122970e()).getType().getSize()));
            textView.setLineSpacing(textView.getResources().getDimension(C18515R.dimen.spacing__0x__half), 1.0f);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.setMargins(0, 0, 0, dimensionPixelSize);
            layoutParams.weight = 1.0f;
            textView.setLayoutParams(layoutParams);
            TextView textView2 = new TextView(context);
            textView2.setTextIsSelectable(((DialogContent) pair.m122971f()).getSelectable());
            textView2.setText(((DialogContent) pair.m122971f()).getText());
            textView2.setTextColor(C0149a.getColor(context, ((DialogContent) pair.m122971f()).getType().getColor()));
            textView2.setTypefaceByStyle(((DialogContent) pair.m122971f()).getType().getType());
            textView2.setTextSize(0, textView2.getResources().getDimension(((DialogContent) pair.m122971f()).getType().getSize()));
            textView2.setLineSpacing(textView2.getResources().getDimension(C18515R.dimen.spacing__0x__half), 1.0f);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.setMargins(0, 0, 0, dimensionPixelSize);
            textView2.setLayoutParams(layoutParams2);
            linearLayout2.addView(textView);
            linearLayout2.addView(textView2);
            linearLayout.addView(linearLayout2);
        }
    }

    private final void addTextContent(LinearLayout mainContainer, Context context, List<DialogContent> dialogContent) throws Resources.NotFoundException {
        LinearLayout linearLayout = (LinearLayout) mainContainer.findViewById(C9671R.id.dialog_content_container);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C18515R.dimen.spacing__2x);
        for (DialogContent dialogContent2 : dialogContent) {
            LinearLayout linearLayout2 = new LinearLayout(context, null);
            linearLayout2.setOrientation(0);
            if (dialogContent2.getType() == ContentType.BULLET) {
                UDSTypographyListItemHelper.INSTANCE.addBulletView(dialogContent2.getType().getColor(), linearLayout2);
            }
            TextView textView = new TextView(context);
            textView.setTextIsSelectable(dialogContent2.getSelectable());
            textView.setText(dialogContent2.getText());
            textView.setTextColor(C0149a.getColor(context, dialogContent2.getType().getColor()));
            textView.setTypefaceByStyle(dialogContent2.getType().getType());
            textView.setTextSize(0, textView.getResources().getDimension(dialogContent2.getType().getSize()));
            textView.setLineSpacing(textView.getResources().getDimension(C18515R.dimen.spacing__0x__half), 1.0f);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.setMargins(0, 0, 0, dimensionPixelSize);
            textView.setLayoutParams(layoutParams);
            linearLayout2.addView(textView);
            linearLayout.addView(linearLayout2);
        }
    }

    private final LinearLayout makeHorizontalLayout(LayoutInflater inflater, Context context, DialogButtonStructure buttonStructure) throws Resources.NotFoundException {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C18515R.dimen.spacing__2x);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(C18515R.dimen.spacing__4x);
        LinearLayout linearLayout = new LinearLayout(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(dimensionPixelSize2, 0, dimensionPixelSize2, 0);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(0);
        int i14 = 0;
        for (Object obj : buttonStructure.getButtons()) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            final DialogButton dialogButton = (DialogButton) obj;
            View viewInflate = inflater.inflate(dialogButton.getStyle().getLayout(), (ViewGroup) null);
            Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.android.design.component.UDSButton");
            UDSButton uDSButton = (UDSButton) viewInflate;
            int i16 = i14 == buttonStructure.getButtons().size() + (-1) ? dimensionPixelSize : 0;
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2, 1.0f);
            layoutParams2.setMargins(dimensionPixelSize, 0, i16, 0);
            uDSButton.setLayoutParams(layoutParams2);
            uDSButton.setText(dialogButton.getText());
            uDSButton.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.android.design.component.dialog.helper.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UDSDialogDefaultHelper.makeHorizontalLayout$lambda$8$lambda$7$lambda$6$lambda$5(dialogButton, view);
                }
            });
            uDSButton.setIconDrawable(dialogButton.getIconDrawable());
            linearLayout.addView(uDSButton);
            i14 = i15;
        }
        return linearLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void makeHorizontalLayout$lambda$8$lambda$7$lambda$6$lambda$5(DialogButton dialogButton, View view) {
        dialogButton.getCompletion().invoke();
    }

    private final LinearLayout makeVerticalLayout(LayoutInflater inflater, Context context, DialogButtonStructure buttonStructure) throws Resources.NotFoundException {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C18515R.dimen.spacing__2x);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(C18515R.dimen.spacing__4x);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        int i14 = 0;
        for (Object obj : buttonStructure.getButtons()) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            final DialogButton dialogButton = (DialogButton) obj;
            View viewInflate = inflater.inflate(dialogButton.getStyle().getLayout(), (ViewGroup) null);
            Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.android.design.component.UDSButton");
            UDSButton uDSButton = (UDSButton) viewInflate;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.setMargins(dimensionPixelSize2, 0, dimensionPixelSize2, 0);
            uDSButton.setLayoutParams(layoutParams);
            uDSButton.setText(dialogButton.getText());
            uDSButton.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.android.design.component.dialog.helper.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UDSDialogDefaultHelper.makeVerticalLayout$lambda$4$lambda$3$lambda$1$lambda$0(dialogButton, view);
                }
            });
            uDSButton.setIconDrawable(dialogButton.getIconDrawable());
            linearLayout.addView(uDSButton);
            if (i14 != buttonStructure.getButtons().size() - 1) {
                int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(C18515R.dimen.sizing__0x__quarter);
                View view = new View(context);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, dimensionPixelSize3);
                layoutParams2.setMargins(0, dimensionPixelSize, 0, dimensionPixelSize);
                view.setLayoutParams(layoutParams2);
                view.setBackgroundColor(C0149a.getColor(context, C18515R.color.dialog__footer__border_color));
                linearLayout.addView(view);
            }
            i14 = i15;
        }
        return linearLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void makeVerticalLayout$lambda$4$lambda$3$lambda$1$lambda$0(DialogButton dialogButton, View view) {
        dialogButton.getCompletion().invoke();
    }

    private final void setupButtons(LayoutInflater inflater, LinearLayout mainContainer, Context context, DialogButtonStructure buttonStructure) throws Resources.NotFoundException {
        LinearLayout linearLayoutMakeVerticalLayout;
        int i14 = WhenMappings.$EnumSwitchMapping$0[buttonStructure.getOrientation().ordinal()];
        if (i14 == 1) {
            linearLayoutMakeVerticalLayout = makeVerticalLayout(inflater, context, buttonStructure);
        } else {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            linearLayoutMakeVerticalLayout = makeHorizontalLayout(inflater, context, buttonStructure);
        }
        mainContainer.addView(linearLayoutMakeVerticalLayout);
    }

    @Override // com.expedia.android.design.component.dialog.helper.UDSDialogHelper
    public void buildDialog(@NotNull LinearLayout mainContainer, @NotNull LayoutInflater inflater, View customView, @NotNull UDSDialogViewModel viewModel) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(mainContainer, "mainContainer");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Context context = mainContainer.getContext();
        loadImageIfApplicable(mainContainer, viewModel.getImageUrl());
        Intrinsics.m123812g(context);
        addTextContent(mainContainer, context, viewModel.getDialogContent());
        addCustomViewToMainContainerIfApplicable(mainContainer, customView);
        setupButtons(inflater, mainContainer, context, viewModel.getButtonStructure());
    }

    @Override // com.expedia.android.design.component.dialog.helper.UDSDialogHelper
    public void buildGridDialog(@NotNull LinearLayout mainContainer, @NotNull LayoutInflater inflater, View customView, @NotNull UDSGridDialogViewModel viewModel) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(mainContainer, "mainContainer");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Context context = mainContainer.getContext();
        loadImageIfApplicable(mainContainer, viewModel.getImageUrl());
        Intrinsics.m123812g(context);
        addGridTextContent(mainContainer, context, viewModel.getDialogGridContent());
        addCustomViewToMainContainerIfApplicable(mainContainer, customView);
        setupButtons(inflater, mainContainer, context, viewModel.getButtonStructure());
    }

    public void loadImageIfApplicable(@NotNull LinearLayout mainContainer, String imageUrl) {
        Intrinsics.checkNotNullParameter(mainContainer, "mainContainer");
    }
}
