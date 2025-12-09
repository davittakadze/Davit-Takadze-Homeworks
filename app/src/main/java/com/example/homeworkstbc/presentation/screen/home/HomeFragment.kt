package com.example.homeworkstbc.presentation.screen.home


import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homeworkstbc.databinding.FragmentHomeBinding
import com.example.homeworkstbc.presentation.common.BaseFragment
import com.example.homeworkstbc.presentation.extension.collectFlow
import com.example.homeworkstbc.presentation.extension.showSnackBar
import com.example.homeworkstbc.presentation.screen.home.post.PostAdapter
import com.example.homeworkstbc.presentation.screen.home.story.StoryAdapter
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HomeFragment : BaseFragment<FragmentHomeBinding>(FragmentHomeBinding::inflate) {
    private val storyAdapter: StoryAdapter by lazy { StoryAdapter() }
    private val postAdapter: PostAdapter by lazy { PostAdapter() }
    private val viewModel: HomeViewModel by viewModels()


    override fun bind() {
        setUpStoryAdapter()
        setUpPostAdapter()
        viewModel.onEvent(HomeEvent.LoadStories)
        viewModel.onEvent(HomeEvent.LoadPosts)
        viewModel.onEvent(HomeEvent.ObserveConnectivity)
        observe()
    }

    private fun setUpStoryAdapter() = with(binding){
        rvStory.adapter = storyAdapter
        rvStory.layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
    }
    private fun setUpPostAdapter() = with(binding){
        rvPost.adapter = postAdapter
        rvPost.layoutManager = LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false)
    }
    private fun observe() = with(binding){
        collectFlow(viewModel.sideEffect) {
            when(it) {
                is HomeSideEffect.ShowError -> root.showSnackBar(it.message)
                is HomeSideEffect.SuccessStory -> storyAdapter.submitList(it.data)
                is HomeSideEffect.SuccessPost -> postAdapter.submitList(it.data)
            }
        }
        collectFlow(viewModel.state) {
            loader.isVisible = it.loader
        }
    }
}