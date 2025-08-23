package com.google.android.libraries.places.widget.internal.p154ui;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.RecentlyNonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.C4095g1;
import androidx.view.InterfaceC4106k0;
import com.expedia.android.maps.api.DefaultPolylineConfiguration;
import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.C18815R;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.net.PlacesClient;
import com.google.android.libraries.places.internal.zzdj;
import com.google.android.libraries.places.internal.zzkp;
import com.google.android.libraries.places.internal.zzle;
import com.google.android.libraries.places.internal.zzlg;
import com.google.android.libraries.places.internal.zzlh;
import com.google.android.libraries.places.internal.zzli;
import com.google.android.libraries.places.internal.zzlp;
import com.google.android.libraries.places.internal.zzls;
import com.google.android.libraries.places.internal.zzlt;
import com.google.android.libraries.places.internal.zzly;
import com.google.android.libraries.places.internal.zzlz;
import com.google.android.libraries.places.widget.listener.PlaceSelectionListener;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;
import mm3.C52609q;
import okio.Segment;
import p005a3.C0149a;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
@SuppressLint({"ValidFragment"})
/* loaded from: classes10.dex */
public final class AutocompleteImplFragment extends Fragment {
    public static final /* synthetic */ int zza = 0;
    private final PlacesClient zzb;
    private final zzle zzc;
    private final zzlz zzd;
    private final zzdj zze;
    private zzlt zzf;
    private PlaceSelectionListener zzg;
    private EditText zzh;
    private RecyclerView zzi;
    private View zzj;
    private View zzk;
    private View zzl;
    private View zzm;
    private View zzn;
    private View zzo;
    private View zzp;
    private View zzq;
    private TextView zzr;
    private TextView zzs;
    private zzp zzt;
    private final zzd zzu;

    public /* synthetic */ AutocompleteImplFragment(int i14, PlacesClient placesClient, zzle zzleVar, zzlz zzlzVar, zzdj zzdjVar, byte[] bArr) {
        this(i14, placesClient, zzleVar, zzlzVar, zzdjVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzi, reason: merged with bridge method [inline-methods] */
    public final /* synthetic */ void zzf(View view) {
        try {
            this.zzf.zzg(this.zzh.getText().toString(), this.zzh.getSelectionEnd());
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzj, reason: merged with bridge method [inline-methods] */
    public final /* synthetic */ void zze(AutocompletePrediction autocompletePrediction, int i14) {
        try {
            this.zzf.zzd(autocompletePrediction, i14);
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzk, reason: merged with bridge method [inline-methods] */
    public final /* synthetic */ void zzd(View view) {
        try {
            this.zzf.zzf();
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzl, reason: merged with bridge method [inline-methods] */
    public final /* synthetic */ void zzb(zzlg zzlgVar) {
        try {
            this.zzk.setVisibility(0);
            this.zzl.setVisibility(0);
            this.zzm.setVisibility(8);
            this.zzn.setVisibility(8);
            this.zzo.setVisibility(0);
            this.zzp.setVisibility(8);
            this.zzq.setVisibility(8);
            this.zzr.setVisibility(8);
            this.zzs.setVisibility(8);
            AutocompleteActivityMode autocompleteActivityMode = AutocompleteActivityMode.FULLSCREEN;
            switch (zzlgVar.zzf() - 1) {
                case 0:
                    if (TextUtils.isEmpty(this.zzc.zzd())) {
                        this.zzk.setVisibility(8);
                    }
                    this.zzh.requestFocus();
                    this.zzh.setText(this.zzc.zzd());
                    EditText editText = this.zzh;
                    editText.setSelection(editText.getText().length());
                    return;
                case 1:
                    this.zzt.submitList(null);
                    this.zzk.setVisibility(8);
                    this.zzh.getText().clear();
                    return;
                case 2:
                    this.zzm.setVisibility(0);
                    return;
                case 3:
                    this.zzs.setVisibility(8);
                    this.zzn.setVisibility(0);
                    this.zzo.setVisibility(8);
                    this.zzq.setVisibility(0);
                    this.zzr.setVisibility(0);
                    return;
                case 4:
                    this.zzt.submitList(zzlgVar.zzb());
                    this.zzp.setVisibility(0);
                    return;
                case 5:
                    this.zzt.submitList(null);
                    this.zzo.setVisibility(8);
                    this.zzq.setVisibility(0);
                    this.zzs.setVisibility(4);
                    this.zzr.setText(getString(C18815R.string.places_autocomplete_no_results_for_query, zzlgVar.zza()));
                    this.zzr.setVisibility(0);
                    return;
                case 6:
                    break;
                case 7:
                default:
                    this.zzg.onPlaceSelected((Place) C52609q.m165296q(zzlgVar.zzc()));
                    return;
                case 8:
                    AutocompletePrediction autocompletePrediction = (AutocompletePrediction) C52609q.m165297r(zzlgVar.zzd(), "Prediction should not be null.");
                    this.zzh.clearFocus();
                    this.zzh.removeTextChangedListener(this.zzu);
                    this.zzh.setText(autocompletePrediction.getPrimaryText(null));
                    this.zzh.addTextChangedListener(this.zzu);
                    break;
                case 9:
                    this.zzg.onError((Status) C52609q.m165296q(zzlgVar.zze()));
                    return;
            }
            this.zzt.submitList(null);
            this.zzo.setVisibility(8);
            this.zzq.setVisibility(0);
            this.zzs.setVisibility(0);
            this.zzr.setText(getString(C18815R.string.places_search_error));
            this.zzr.setVisibility(0);
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            zzly zzlyVar = new zzly(this.zzc.zzc(), this.zzc.zza(), this.zzc.zzd(), this.zze);
            zzlt zzltVar = (zzlt) new C4095g1(this, new zzls(new zzlp(this.zzb, this.zzc, zzlyVar.zzc(), 2), zzlyVar, this.zzd)).m18687a(zzlt.class);
            this.zzf = zzltVar;
            zzltVar.zzb(bundle);
            requireActivity().getOnBackPressedDispatcher().m4805i(this, new zza(this, true));
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.zzf.zzk();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.zzf.zzi();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.zzf.zzh();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(@RecentlyNonNull final View view, Bundle bundle) {
        try {
            this.zzh = (EditText) view.findViewById(C18815R.id.places_autocomplete_search_bar);
            this.zzi = (RecyclerView) view.findViewById(C18815R.id.places_autocomplete_list);
            this.zzj = view.findViewById(C18815R.id.places_autocomplete_back_button);
            this.zzk = view.findViewById(C18815R.id.places_autocomplete_clear_button);
            this.zzl = view.findViewById(C18815R.id.places_autocomplete_search_bar_separator);
            this.zzm = view.findViewById(C18815R.id.places_autocomplete_progress);
            this.zzn = view.findViewById(C18815R.id.places_autocomplete_try_again_progress);
            this.zzo = view.findViewById(C18815R.id.places_autocomplete_powered_by_google);
            this.zzp = view.findViewById(C18815R.id.places_autocomplete_powered_by_google_separator);
            this.zzq = view.findViewById(C18815R.id.places_autocomplete_sad_cloud);
            this.zzr = (TextView) view.findViewById(C18815R.id.places_autocomplete_error_message);
            this.zzs = (TextView) view.findViewById(C18815R.id.places_autocomplete_try_again);
            this.zzh.addTextChangedListener(this.zzu);
            this.zzh.setOnFocusChangeListener(new zze(null));
            this.zzh.setHint(TextUtils.isEmpty(this.zzc.zze()) ? zzlh.zzc(requireContext(), C18815R.string.places_autocomplete_search_hint) : this.zzc.zze());
            AutocompleteActivityMode autocompleteActivityMode = AutocompleteActivityMode.FULLSCREEN;
            int iOrdinal = this.zzc.zza().ordinal();
            if (iOrdinal == 0) {
                view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.google.android.libraries.places.widget.internal.ui.zzf
                    @Override // android.view.View.OnApplyWindowInsetsListener
                    public final /* synthetic */ WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                        int i14 = AutocompleteImplFragment.zza;
                        View view3 = view;
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
                        if (marginLayoutParams != null) {
                            marginLayoutParams.setMargins(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
                            view3.setLayoutParams(marginLayoutParams);
                        }
                        return windowInsets;
                    }
                });
                int iZzk = this.zzc.zzk();
                int iZzl = this.zzc.zzl();
                if (Color.alpha(iZzk) < 255) {
                    iZzk = 0;
                }
                if (iZzk != 0 && iZzl != 0) {
                    int iZza = zzli.zza(iZzk, C0149a.getColor(requireContext(), C18815R.color.places_text_white_alpha_87), C0149a.getColor(requireContext(), C18815R.color.places_text_black_alpha_87));
                    int iZza2 = zzli.zza(iZzk, C0149a.getColor(requireContext(), C18815R.color.places_text_white_alpha_26), C0149a.getColor(requireContext(), C18815R.color.places_text_black_alpha_26));
                    view.findViewById(C18815R.id.places_autocomplete_search_bar_container).setBackgroundColor(iZzk);
                    Window window = requireActivity().getWindow();
                    window.setStatusBarColor(iZzl);
                    if (zzli.zzb(iZzl, -1, DefaultPolylineConfiguration.color)) {
                        window.getDecorView().setSystemUiVisibility(Segment.SIZE);
                    }
                    this.zzh.setTextColor(iZza);
                    this.zzh.setHintTextColor(iZza2);
                    zzli.zzc((ImageView) this.zzj, iZza);
                    zzli.zzc((ImageView) this.zzk, iZza);
                }
            } else if (iOrdinal == 1) {
                requireActivity().getWindow().addFlags(67108864);
                view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.google.android.libraries.places.widget.internal.ui.zzg
                    @Override // android.view.View.OnApplyWindowInsetsListener
                    public final /* synthetic */ WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                        int i14 = AutocompleteImplFragment.zza;
                        View view3 = view;
                        view3.setPaddingRelative(view3.getPaddingStart(), windowInsets.getSystemWindowInsetTop(), view3.getPaddingEnd(), view3.getPaddingBottom());
                        return windowInsets;
                    }
                });
            }
            this.zzj.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.internal.ui.zzh
                @Override // android.view.View.OnClickListener
                public final /* synthetic */ void onClick(View view2) {
                    this.zza.zzc(view2);
                }
            });
            this.zzk.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.internal.ui.zzi
                @Override // android.view.View.OnClickListener
                public final /* synthetic */ void onClick(View view2) {
                    this.zza.zzd(view2);
                }
            });
            this.zzs.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.internal.ui.zzk
                @Override // android.view.View.OnClickListener
                public final /* synthetic */ void onClick(View view2) {
                    this.zza.zzf(view2);
                }
            });
            this.zzt = new zzp(new zzq() { // from class: com.google.android.libraries.places.widget.internal.ui.zzj
                @Override // com.google.android.libraries.places.widget.internal.p154ui.zzq
                public final /* synthetic */ void zza(AutocompletePrediction autocompletePrediction, int i14) {
                    this.zza.zze(autocompletePrediction, i14);
                }
            });
            this.zzi.setLayoutManager(new LinearLayoutManager(requireContext()));
            this.zzi.setItemAnimator(new zzn(getResources()));
            this.zzi.setAdapter(this.zzt);
            this.zzi.addOnScrollListener(new zzb(this));
            this.zzf.zza().m18669j(getViewLifecycleOwner(), new InterfaceC4106k0() { // from class: com.google.android.libraries.places.widget.internal.ui.zzl
                @Override // androidx.view.InterfaceC4106k0
                public final /* synthetic */ void onChanged(Object obj) {
                    this.zza.zzb((zzlg) obj);
                }
            });
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    public final void zza(@RecentlyNonNull PlaceSelectionListener placeSelectionListener) {
        this.zzg = placeSelectionListener;
    }

    public final /* synthetic */ void zzc(View view) {
        this.zzf.zzj();
    }

    public final /* synthetic */ zzlt zzg() {
        return this.zzf;
    }

    public final /* synthetic */ EditText zzh() {
        return this.zzh;
    }

    private AutocompleteImplFragment(int i14, PlacesClient placesClient, zzle zzleVar, zzlz zzlzVar, zzdj zzdjVar) {
        super(i14);
        this.zzu = new zzd(this, null);
        this.zzb = placesClient;
        this.zzc = zzleVar;
        this.zzd = zzlzVar;
        this.zze = zzdjVar;
    }
}
