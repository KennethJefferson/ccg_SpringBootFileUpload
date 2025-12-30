/**
 * Main JavaScript file for AJAX-based multiple file upload.
 *
 * Uses jQuery to:
 * - Prevent default form submission
 * - Send files asynchronously via AJAX
 * - Display upload results without page reload
 */

$(document).ready(function() {

    // Handle form submission
    $('#submitButton').click(function(event) {
        // Prevent default form submission behavior
        event.preventDefault();

        // Trigger AJAX upload
        ajaxSubmit();
    });

    /**
     * Submit files via AJAX request.
     */
    function ajaxSubmit() {
        // Get the form element
        var form = $('#formData')[0];

        // Create FormData object from form
        var formData = new FormData(form);

        // Show loading indicator
        $('#loadingIndicator').addClass('show');

        // Reset result box styling
        $('#result')
            .removeClass('success error')
            .html('<span class="text-muted">Uploading...</span>');

        // Send AJAX request
        $.ajax({
            type: 'POST',
            enctype: 'multipart/form-data',
            url: '/upload/multiple',
            data: formData,
            processData: false,  // Prevent jQuery from transforming data
            contentType: false,  // Let browser set content type with boundary
            cache: false,
            timeout: 600000,     // 10 minute timeout for large files

            /**
             * Handle successful upload.
             */
            success: function(data) {
                console.log('Upload successful:', data);

                // Hide loading indicator
                $('#loadingIndicator').removeClass('show');

                // Display success message
                $('#result')
                    .addClass('success')
                    .html('<strong>✅ Success!</strong><br>' + data);

                // Reset form
                form.reset();

                // Stop event propagation
                return false;
            },

            /**
             * Handle upload error.
             */
            error: function(xhr, status, error) {
                console.error('Upload error:', error);

                // Hide loading indicator
                $('#loadingIndicator').removeClass('show');

                // Display error message
                var errorMsg = xhr.responseText || error || 'Unknown error occurred';
                $('#result')
                    .addClass('error')
                    .html('<strong>❌ Error!</strong><br>' + errorMsg);

                // Stop event propagation
                return false;
            }
        });
    }

    /**
     * Display selected file names when files are chosen.
     */
    $('#files').change(function() {
        var fileInput = $(this)[0];
        var fileCount = fileInput.files.length;

        if (fileCount > 0) {
            var fileNames = [];
            for (var i = 0; i < fileCount; i++) {
                fileNames.push(fileInput.files[i].name);
            }

            $('#result')
                .removeClass('success error')
                .html('<strong>Selected files:</strong><br>' + fileNames.join('<br>'));
        }
    });
});
