package com.qualtrics.digital;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AbstractC1559a;
import androidx.appcompat.app.AppCompatActivity;
import com.google.gson.C19427e;
import com.onetrust.otpublishers.headless.Public.OTBannerHeightRatio;
import com.qualtrics.C19851R;

/* loaded from: classes11.dex */
public class QualtricsPopOverFragment extends Fragment {
    public static final String CLOSE_DIALOG = "Close Dialog";
    private static final String CREATIVE_DEFINITION_KEY = "CREATIVE_DEFINITION";
    private static final int DIALOG_WIDTH = 260;
    private static final String WIDTH_KEY = "WIDTH";
    OnCreativeButtonPressedListener mButtonPressListener;

    public interface OnCreativeButtonPressedListener {
        void onCreativeButtonPressed(String str);
    }

    private boolean areButtonsMultiline(int i14, TextView textView, PopOverCreative popOverCreative) {
        float fMeasureText;
        Paint paint = new Paint();
        paint.setTextSize(textView.getTextSize());
        float fMeasureText2 = paint.measureText(popOverCreative.CreativeDefinition.Options.Buttons.ButtonOne.Text);
        Buttons buttons = popOverCreative.CreativeDefinition.Options.Buttons;
        if (buttons.Number != 2) {
            return false;
        }
        fMeasureText = paint.measureText(buttons.ButtonTwo.Text);
        String str = popOverCreative.CreativeDefinition.Options.Buttons.ButtonStyle;
        str.getClass();
        switch (str) {
            case "full":
                float fConvertDpToPixel = (i14 / 2) - (convertDpToPixel(16.0f) * 2);
                return fMeasureText2 >= fConvertDpToPixel || fMeasureText >= fConvertDpToPixel;
            case "link":
                return (fMeasureText2 + fMeasureText) + ((float) (convertDpToPixel(20.0f) * 2)) > ((float) i14);
            case "standard":
                return (fMeasureText2 + fMeasureText) + ((float) (((convertDpToPixel(20.0f) * 2) + (convertDpToPixel(16.0f) * 4)) + convertDpToPixel(20.0f))) > ((float) i14);
            default:
                return false;
        }
    }

    private void buildCloseButton(LinearLayout linearLayout, PopOverCreative popOverCreative) {
        if (!shouldShowCloseButton(popOverCreative.CreativeDefinition.Options.Buttons)) {
            linearLayout.setShowDividers(3);
            return;
        }
        linearLayout.setShowDividers(2);
        LinearLayout linearLayout2 = new LinearLayout(getActivity());
        linearLayout2.setOrientation(0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.leftMargin = convertDpToPixel(20.0f);
        layoutParams.rightMargin = convertDpToPixel(20.0f);
        linearLayout2.setLayoutParams(layoutParams);
        View view = new View(getActivity());
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, 0);
        layoutParams2.weight = 1.0f;
        view.setLayoutParams(layoutParams2);
        linearLayout2.addView(view);
        String str = popOverCreative.CreativeDefinition.Options.Buttons.CloseButtonColor;
        ImageView imageView = new ImageView(getActivity());
        imageView.setContentDescription(CLOSE_DIALOG);
        imageView.setId(C19851R.id.dialogCloseButton);
        imageView.setImageResource(C19851R.drawable.ic_close_black_24dp);
        imageView.setColorFilter(Color.parseColor(str));
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(11);
        imageView.setLayoutParams(layoutParams3);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.qualtrics.digital.QualtricsPopOverFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                QualtricsPopOverFragment qualtricsPopOverFragment = QualtricsPopOverFragment.this;
                OnCreativeButtonPressedListener onCreativeButtonPressedListener = qualtricsPopOverFragment.mButtonPressListener;
                if (onCreativeButtonPressedListener != null) {
                    onCreativeButtonPressedListener.onCreativeButtonPressed("negative");
                } else {
                    qualtricsPopOverFragment.getActivity().finish();
                }
            }
        });
        linearLayout2.addView(imageView);
        linearLayout.addView(linearLayout2);
    }

    private void buildDialogLayout(LinearLayout linearLayout, int i14, PopOverCreative popOverCreative) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i14, -2);
        layoutParams.addRule(13);
        layoutParams.topMargin = convertDpToPixel(40.0f);
        layoutParams.bottomMargin = convertDpToPixel(40.0f);
        linearLayout.setPadding(0, convertDpToPixel(16.0f), 0, 0);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setGravity(1);
        linearLayout.setOrientation(1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor(popOverCreative.CreativeDefinition.Options.SizeAndStyle.InterceptColor));
        gradientDrawable.setCornerRadius(convertDpToPixel(popOverCreative.CreativeDefinition.Options.SizeAndStyle.BorderRadius));
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setElevation(popOverCreative.CreativeDefinition.Options.SizeAndStyle.getDropShadow());
    }

    private void buildMessageSection(LinearLayout linearLayout, TextView textView, TextView textView2) {
        if (!textView.getText().equals("")) {
            linearLayout.addView(textView);
        }
        if (textView2.getText().equals("")) {
            return;
        }
        linearLayout.addView(textView2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.widget.TextView configureButton(android.widget.TextView r22, com.qualtrics.digital.Buttons r23, final com.qualtrics.digital.ButtonOptions r24, boolean r25, boolean r26, android.widget.LinearLayout r27) {
        /*
            Method dump skipped, instructions count: 452
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.QualtricsPopOverFragment.configureButton(android.widget.TextView, com.qualtrics.digital.Buttons, com.qualtrics.digital.ButtonOptions, boolean, boolean, android.widget.LinearLayout):android.widget.TextView");
    }

    @NonNull
    private LinearLayout getButtonLayout(boolean z14, int i14) {
        LinearLayout linearLayout = new LinearLayout(getActivity());
        linearLayout.setOrientation(0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int iConvertDpToPixel = convertDpToPixel(25.0f);
        layoutParams.topMargin = (iConvertDpToPixel / 2) + i14;
        if (!z14) {
            layoutParams.bottomMargin = iConvertDpToPixel;
        }
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setGravity(17);
        return linearLayout;
    }

    private RelativeLayout getDialogContainer(PopOverCreative popOverCreative) {
        RelativeLayout relativeLayout = new RelativeLayout(getActivity());
        relativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        relativeLayout.setBackgroundColor(popOverCreative.CreativeDefinition.Options.SizeAndStyle.getShadowBoxColor());
        relativeLayout.setClipToOutline(true);
        return relativeLayout;
    }

    private int getDialogWidth(int i14) {
        int iConvertDpToPixel = convertDpToPixel(260.0f);
        return i14 < iConvertDpToPixel - convertDpToPixel(40.0f) ? i14 - convertDpToPixel(40.0f) : iConvertDpToPixel;
    }

    @NonNull
    private TextView getMessageDescription(int i14, TextView textView, PopOverCreative popOverCreative) {
        TextView textView2 = new TextView(getActivity());
        textView2.setContentDescription(popOverCreative.CreativeDefinition.Options.Description.Text);
        textView2.setId(C19851R.id.popOverDescription);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 17;
        layoutParams.leftMargin = convertDpToPixel(20.0f);
        layoutParams.rightMargin = convertDpToPixel(20.0f);
        int i15 = i14 / 2;
        layoutParams.topMargin = i15;
        layoutParams.bottomMargin = i15;
        textView2.setLayoutParams(layoutParams);
        textView2.setText(popOverCreative.CreativeDefinition.Options.Description.Text);
        textView2.setTextColor(Color.parseColor(popOverCreative.CreativeDefinition.Options.Description.Color));
        if (popOverCreative.CreativeDefinition.Options.Description.Bold) {
            textView2.setTypeface(textView.getTypeface(), 1);
        }
        textView2.setTextSize(2, popOverCreative.CreativeDefinition.Options.Description.getTextSize());
        textView2.setTextAlignment(popOverCreative.CreativeDefinition.Options.Description.getAlignment());
        return textView2;
    }

    @NonNull
    private TextView getMessageTitle(PopOverCreative popOverCreative) {
        TextView textView = new TextView(getActivity());
        textView.setContentDescription(popOverCreative.CreativeDefinition.Options.Title.Text);
        textView.setId(C19851R.id.popOverTitle);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.leftMargin = convertDpToPixel(20.0f);
        layoutParams.rightMargin = convertDpToPixel(20.0f);
        layoutParams.gravity = 17;
        textView.setLayoutParams(layoutParams);
        textView.setText(popOverCreative.CreativeDefinition.Options.Title.Text);
        textView.setTextColor(Color.parseColor(popOverCreative.CreativeDefinition.Options.Title.Color));
        if (popOverCreative.CreativeDefinition.Options.Title.Bold) {
            textView.setTypeface(textView.getTypeface(), 1);
        }
        textView.setTextSize(2, popOverCreative.CreativeDefinition.Options.Title.getTextSize());
        textView.setTextAlignment(popOverCreative.CreativeDefinition.Options.Title.getAlignment());
        return textView;
    }

    public static QualtricsPopOverFragment newInstance(String str, int i14) {
        QualtricsPopOverFragment qualtricsPopOverFragment = new QualtricsPopOverFragment();
        Bundle bundle = new Bundle(2);
        bundle.putString(CREATIVE_DEFINITION_KEY, str);
        bundle.putInt(WIDTH_KEY, i14);
        qualtricsPopOverFragment.setArguments(bundle);
        return qualtricsPopOverFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setButtonPressListener(Context context) {
        try {
            this.mButtonPressListener = (OnCreativeButtonPressedListener) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context.toString() + " must implement OnCreativeButtonPressListener");
        }
    }

    private boolean shouldShowCloseButton(Buttons buttons) {
        String str = buttons.CloseButtonColor;
        return (str == null || str.equals("")) ? false : true;
    }

    public int convertDpToPixel(float f14) {
        return DisplayUtils.convertDpToPixel(f14, getResources());
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        setButtonPressListener(activity);
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String string = getArguments().getString(CREATIVE_DEFINITION_KEY);
        if (string == null) {
            Log.e("Qualtrics", "Error getting creative definition in pop over fragment. Display aborted.");
            return null;
        }
        int i14 = getArguments().getInt(WIDTH_KEY);
        PopOverCreative popOverCreative = (PopOverCreative) new C19427e().m53906l(string, PopOverCreative.class);
        RelativeLayout dialogContainer = getDialogContainer(popOverCreative);
        LinearLayout linearLayout = new LinearLayout(getActivity());
        int dialogWidth = getDialogWidth(i14);
        convertDpToPixel(16.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RectShape());
        shapeDrawable.getPaint().setColor(0);
        shapeDrawable.setIntrinsicHeight(convertDpToPixel(popOverCreative.CreativeDefinition.Options.SizeAndStyle.getContentSpacing()));
        shapeDrawable.setIntrinsicWidth(dialogWidth);
        linearLayout.setDividerDrawable(shapeDrawable);
        buildDialogLayout(linearLayout, dialogWidth, popOverCreative);
        dialogContainer.addView(linearLayout);
        buildCloseButton(linearLayout, popOverCreative);
        TextView messageTitle = getMessageTitle(popOverCreative);
        buildMessageSection(linearLayout, messageTitle, getMessageDescription(convertDpToPixel(18.0f), messageTitle, popOverCreative));
        LinearLayout buttonLayout = getButtonLayout(popOverCreative.CreativeDefinition.Options.Buttons.ButtonStyle.equals(OTBannerHeightRatio.FULL), shapeDrawable.getIntrinsicHeight());
        LinearLayout linearLayout2 = new LinearLayout(getActivity());
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout2.setOrientation(1);
        TextView textView = new TextView(getActivity());
        textView.setTextSize(2, 18.0f);
        textView.setText(popOverCreative.CreativeDefinition.Options.Buttons.ButtonOne.Text);
        boolean zAreButtonsMultiline = areButtonsMultiline(dialogWidth, textView, popOverCreative);
        if (zAreButtonsMultiline) {
            buttonLayout.setOrientation(1);
        }
        linearLayout2.addView(buttonLayout);
        Buttons buttons = popOverCreative.CreativeDefinition.Options.Buttons;
        View viewConfigureButton = configureButton(textView, buttons, buttons.ButtonOne, zAreButtonsMultiline, true, buttonLayout);
        viewConfigureButton.setContentDescription(popOverCreative.CreativeDefinition.Options.Buttons.ButtonOne.Text + " button");
        viewConfigureButton.setId(C19851R.id.popOverButtonOne);
        if (popOverCreative.CreativeDefinition.Options.Buttons.Number == 2) {
            TextView textView2 = new TextView(getActivity());
            textView2.setContentDescription(popOverCreative.CreativeDefinition.Options.Buttons.ButtonTwo.Text + " button");
            textView2.setId(C19851R.id.popOverButtonTwo);
            textView2.setText(popOverCreative.CreativeDefinition.Options.Buttons.ButtonTwo.Text);
            Buttons buttons2 = popOverCreative.CreativeDefinition.Options.Buttons;
            View viewConfigureButton2 = configureButton(textView2, buttons2, buttons2.ButtonTwo, zAreButtonsMultiline, false, buttonLayout);
            if (zAreButtonsMultiline) {
                buttonLayout.addView(viewConfigureButton2);
                buttonLayout.addView(viewConfigureButton);
            } else {
                buttonLayout.addView(viewConfigureButton);
                buttonLayout.addView(viewConfigureButton2);
            }
        } else {
            buttonLayout.addView(viewConfigureButton);
        }
        linearLayout.addView(linearLayout2);
        return dialogContainer;
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        AbstractC1559a supportActionBar = ((AppCompatActivity) getActivity()).getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.mo5010k();
        }
    }

    @Override // android.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        setButtonPressListener(context);
    }
}
